package Observers;

import Models.Message;

public class DBObserver implements Observer{
    private static DBObserver instance = new DBObserver();
    private DBObserver(){};

    public static DBObserver getInstance(){
        return instance;
    }
    
    @Override
    public void log(Message msg) {
        System.out.println("DB     -> | " + msg.getDateTime() + " | " + "[" + msg.getLevel() + "] " + msg.getMsg());
    }
}
