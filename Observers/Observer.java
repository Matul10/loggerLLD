package Observers;

import Models.Message;

public interface Observer {
    void log(Message msg);
}
