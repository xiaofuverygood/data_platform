#!/bin/bash
source /etc/profile
APP_PATH=/root/data_platform
cd "${APP_PATH}"

OPER=$1
JAVA_OPTS='-Xms4096m -Xmx8192m -Xss2048k'
APP_NAME=data_platform-pkg.jar
LOG_NAME=output.log

#用来提示输入参数
usage() {
    BASENAME=$(basename "$0")
    echo "Usage: ${BASENAME} [start|stop|restart|status]"
    exit 1
}

#获取进程PID
get_pid(){
    PIDS=`ps -ef | grep $APP_NAME | grep -v grep | awk '{print $2}'`
    PID_COUNTS=$(echo ${PIDS} | awk '{print NF}')
    #如果不存在返回1，存在返回0
    if [[ ${PID_COUNTS} -gt 1 ]]; then
        echo "Error, Multiple processes found"
        exit 0
    fi
}

#启动方法
start_app(){
    get_pid
    if [ -n "$PIDS" ]; then
        echo "${APP_NAME} is already running. pid=${PIDS} ."
    else
        echo "starting ${APP_PATH}/${APP_NAME} ..."
        nohup java $JAVA_OPTS -jar $APP_NAME > $LOG_NAME 2>&1 &
    fi
}

#停止方法
stop_app(){
    get_pid
    if [ -z "$PIDS" ]; then
        echo "${APP_NAME} is not started!"
    else
        echo "stopping "${APP_NAME}" ..."
        kill -9 $PIDS
    fi
}

#输出运行状态
status_app(){
    get_pid
    if [[ ${PIDS} -eq 0 ]]; then
        echo ">>>${APP_NAME} is NOT running."
    else
        echo ">>>${APP_NAME} is running. Pid is ${PIDS}"
    fi
}


#根据输入参数，选择执行对应方法，不输入则执行使用说明
case "$OPER" in
    "start")
        start_app
        ;;
    "stop")
        stop_app
        ;;
    "status")
        status_app
        ;;
    "restart")
        stop_app
        sleep 2
        start_app
        ;;
    *)
        usage
        ;;
esac
