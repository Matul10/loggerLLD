package Observers;

import Models.Message;

public class ConsoleObserver implements Observer{
    private static ConsoleObserver instance = new ConsoleObserver();
    private ConsoleObserver(){};

    public static ConsoleObserver getInstance(){
        return instance;
    }
    @Override
    public void log(Message msg) {
        System.out.println("CONSOLE-> | " + msg.getDateTime() + " | " + "[" + msg.getLevel() + "] " + msg.getMsg());
    }
}
