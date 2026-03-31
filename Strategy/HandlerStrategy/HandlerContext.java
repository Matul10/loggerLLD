package Strategy.HandlerStrategy;

import java.time.LocalDateTime;

public class HandlerContext {
    private LogHandler strategy;
    private static HandlerContext instance = new HandlerContext();

    private HandlerContext(){};

    public static HandlerContext getInstance(){
        return instance;
    }

    public void formatMsgAndBroadCast(LocalDateTime dateTime, String msg){
         strategy.notifyAppenders(dateTime, msg);
    }

    public void setStrategy(LogHandler strategy){
        this.strategy = strategy;
    }
}
