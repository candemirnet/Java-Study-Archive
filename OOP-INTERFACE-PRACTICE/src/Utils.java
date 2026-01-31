public class Utils {
    public static void runnerLog(Logger[] loggers,String message){
        for(Logger logger: loggers){
            logger.log(message);
        }
    }
}
