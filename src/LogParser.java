import java.util.*;
import java.util.regex.Pattern;
import java.util.regex.*;

public class LogParser {
    private static final Pattern logPattern = Pattern.compile(
            "^(\\d{4}-\\d{2}-\\d{2} \\d{2}:\\d{2}:\\d{2})\\s+(INFO|WARN|ERROR)\\s+(\\w+)\\s+(.*)$"
    );
    private static Pattern keyValPattern = Pattern.compile(
            "(\\w+)=([^\\s]+)"
    );
    public LogEntry parse(String line){
        Matcher matcher = logPattern.matcher(line);
        if (!matcher.matches()){
            return null;
        }
        String timeStamp = matcher.group(1);
        String level = matcher.group(2);
        String service = matcher.group(3);
        String message = matcher.group(4);

        Map<String, String> metadata = extractMessage(message);
        return new LogEntry(timeStamp, level, service, message, metadata);

    }

    private Map<String, String> extractMessage(String message){
        Matcher matcher = keyValPattern.matcher(message);
        Map<String, String> metadata = new HashMap<>();
        while(matcher.find()){
            metadata.put(matcher.group(1), matcher.group(2));
        }
        return metadata;
    }

}
