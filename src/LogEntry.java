import java.util.HashMap;
import java.util.Map;

public class LogEntry {
    private String timestamp;
    private String level;
    private String service;
    private String message;
    private Map<String, String> metadata;

    public LogEntry(String timestamp, String level, String service, String message, Map<String, String> metadata){
        this.timestamp = timestamp;
        this.level = level;
        this.service = service;
        this.message = message;
        this.metadata = metadata;

    }
    public String getTimestamp(){
        return timestamp;
    }
    public String getLevel(){
        return level;
    }

    public String getService(){
        return service;
    }

    public String getMessage(){
        return message;
    }
    public Map<String, String> getMetadata(){
        return metadata;
    }
}
