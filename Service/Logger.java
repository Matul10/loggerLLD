package Service;

import Enums.LogLevel;
import Factory.HandlerFactory;
import Strategy.HandlerStrategy.HandlerContext;

import java.time.LocalDateTime;

public class Logger {
    private static Logger instance = new Logger();
    private Logger(){
        LogSinkHandler.buildLevelObserverMapping();
    };
    public static Logger getInstance(){
        return instance;
    }


    private void logData(String msg, LogLevel level){
        HandlerContext handlerContext = HandlerContext.getInstance();
        handlerContext.setStrategy(HandlerFactory.get(level));

        handlerContext.formatMsgAndBroadCast(LocalDateTime.now(),msg);

    }

    public void info(String msg){
        logData(msg,LogLevel.INFO);
    }
    public void warn(String msg){
        logData(msg,LogLevel.WARN);
    }
    public void error(String msg){
        logData(msg,LogLevel.ERROR);
    }

}
