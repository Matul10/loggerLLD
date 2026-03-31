package Factory;

import Enums.AppenderSource;
import Observers.ConsoleObserver;
import Observers.DBObserver;
import Observers.Observer;
import Observers.ServerObserver;

public class ObserverFactory {
    public static Observer get(AppenderSource out){
        return switch (out){
            case DB -> DBObserver.getInstance();
            case CONSOLE -> ConsoleObserver.getInstance();
            case SERVER -> ServerObserver.getInstance();
            default -> throw new IllegalArgumentException(" Invalid output Source");
        };
    }
}
