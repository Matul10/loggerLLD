//package Formatter;
//
//import Models.Message;
//
//import java.time.LocalDateTime;
//
//public class JsonFormatter implements Formatter{
//    @Override
//    public Message formatMessage(LocalDateTime dateTime, String msg) {
//        String newMsg = "{ " + msg + " }";
//        Message finalMessage = new Message(dateTime, newMsg);
//        return finalMessage;
//    }
//}
