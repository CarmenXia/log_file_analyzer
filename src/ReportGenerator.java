import java.util.*;
// log level summary;
// log service summary;
public class ReportGenerator {
    public void logLevelSummary(Map<String, Long> leveState){
        System.out.println("Log level summary:");
        leveState.forEach((level, count) ->
                System.out.println(level + ": " + count));

    }

    public void logServiceSummary(Map<String, Long> serviceState){
        serviceState.forEach((service, count)->
                System.out.println(service + ":" + count));
    }
}
