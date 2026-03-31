package Strategy.HandlerStrategy;

import Enums.LogLevel;

public class InfoHandler extends LogHandler {
    @Override
    protected LogLevel getLevel() {
        return LogLevel.INFO;
    }

}
