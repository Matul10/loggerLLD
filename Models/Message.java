package Models;

import Enums.LogLevel;

import java.time.LocalDateTime;

public class Message {
    private LocalDateTime dateTime;
    private String msg;
    private LogLevel level;

    public Message(LocalDateTime dateTime, String msg, LogLevel level){
        this.dateTime = dateTime;
        this.msg = msg;
        this.level  = level;
    }

    public LocalDateTime getDateTime(){
        return this.dateTime;
    }

    public String getMsg(){
        return this.msg;
    }
    public LogLevel getLevel(){
        return this.level;
    }
}
