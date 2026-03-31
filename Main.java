import Service.Logger;

public class Main {
    public static void main(String[] args) {

          Logger logger = Logger.getInstance();
          logger.info("this is a normal msg");
          logger.warn("this is a warning msg");
          logger.error("this is a error msg ");

    }
}
