package Service;

import Enums.AppenderSource;
import Enums.LogLevel;
import Factory.ObserverFactory;
import Observers.Observer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LogSinkHandler {
    private static Map<LogLevel, List<Observer>> levelObserverMapping = new HashMap<>();

    public static void addLevelObserverMapping(LogLevel level , List<Observer> observerList){
        levelObserverMapping.put(level,observerList);
    }

    public static void buildLevelObserverMapping(){

        LogSinkHandler.addLevelObserverMapping(LogLevel.INFO,List.of(
                ObserverFactory.get(AppenderSource.CONSOLE)
                ));

        LogSinkHandler.addLevelObserverMapping(LogLevel.WARN,List.of(
                ObserverFactory.get(AppenderSource.CONSOLE),
                ObserverFactory.get(AppenderSource.DB)
        ));

        LogSinkHandler.addLevelObserverMapping(LogLevel.ERROR,List.of(
                ObserverFactory.get(AppenderSource.CONSOLE),
                ObserverFactory.get(AppenderSource.DB),
                ObserverFactory.get(AppenderSource.SERVER)
        ));

    }

    public static List<Observer> getObservers(LogLevel level){
        return levelObserverMapping.get(level);
    }
}
