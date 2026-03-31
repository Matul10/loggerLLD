package Strategy.HandlerStrategy;

import Enums.LogLevel;
import Models.Message;
import Observers.Observer;
import Service.LogSinkHandler;

import java.time.LocalDateTime;
import java.util.List;

public abstract class LogHandler {
    protected abstract LogLevel getLevel();

    public void notifyAppenders(LocalDateTime dateTime, String msg) {
        Message message = new Message(dateTime, msg,getLevel());
        List<Observer> observerList = getObservers();
        for(Observer o : observerList){
            o.log(message);
        }
    }

    public List<Observer> getObservers() {
        return LogSinkHandler.getObservers(getLevel());
    }
}
