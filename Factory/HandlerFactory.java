package Factory;

import Enums.LogLevel;
import Strategy.HandlerStrategy.ErrorHandler;
import Strategy.HandlerStrategy.InfoHandler;
import Strategy.HandlerStrategy.LogHandler;
import Strategy.HandlerStrategy.WarnHandler;

public class HandlerFactory {
    public static LogHandler get(LogLevel level){
        return switch (level){
            case INFO -> new InfoHandler();
            case WARN -> new WarnHandler();
            case ERROR -> new ErrorHandler();
            default -> throw new IllegalArgumentException("invalid logging level");
        };
    }
}
