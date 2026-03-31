package Strategy.HandlerStrategy;

import Enums.LogLevel;

public class WarnHandler extends LogHandler {
    @Override
    protected LogLevel getLevel() {
        return LogLevel.WARN;
    }
}
