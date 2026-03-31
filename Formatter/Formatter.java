package Formatter;

import Models.Message;

import java.time.LocalDateTime;

public interface Formatter {
     Message formatMessage(LocalDateTime dateTime, String msg);
}
