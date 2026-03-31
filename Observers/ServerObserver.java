package Observers;

import Models.Message;

public class ServerObserver implements Observer{
    private static ServerObserver instance = new ServerObserver();
    private ServerObserver(){};

    public static ServerObserver getInstance(){
        return instance;
    }

    @Override
    public void log(Message msg) {
        System.out.println("SERVER -> | " + msg.getDateTime() + " | " + "[" + msg.getLevel() + "] " +  msg.getMsg());
    }
}
