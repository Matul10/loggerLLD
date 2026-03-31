package Strategy.HandlerStrategy;

import Enums.LogLevel;

public class ErrorHandler extends LogHandler {
    @Override
    protected LogLevel getLevel() {
        return LogLevel.ERROR;
    }
}
