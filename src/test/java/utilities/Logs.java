package utilities;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Logs {

//    public static Logger log = Logger.getLogger(Logs.class.getName());

    public static Logger log = LogManager.getLogger(Logs.class.getName());

    public static void StartTestCase(String sTestCaseName){
        log.info("......................"+sTestCaseName+" is started");

    }

    public static void EndTestCase(String sTestCaseName){
        log.info("......................"+sTestCaseName+" Ended");

    }
    public static void info(String info){
        log.info(info);
    }

    public static void Warn(String warn){
        log.warn(warn);
    }

    public static void Error(String Error){
        log.error(Error);
    }

    public static void fatal(String fatal){
        log.fatal(fatal);
    }

    public static void debug(String debug){
        log.debug(debug);
    }



}
