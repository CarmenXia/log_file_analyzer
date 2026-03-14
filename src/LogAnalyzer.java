import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// count errors;
// count logs by level;
// count logs by service;
public class LogAnalyzer {
    public Long logErrorCount(List<LogEntry> lines){
        return lines.stream().filter(
                logEntry -> logEntry.getLevel().equals("ERROR")
        ).count();
    }

    public Map<String, Long> logLevelCount(List<LogEntry> lines){
        return lines.stream().collect(
                Collectors.groupingBy(
                        LogEntry::getLevel,
                        Collectors.counting()
                )
        );
    }

    public Map<String, Long> logServiceCount(List<LogEntry> lines){
        return lines.stream().collect(
                Collectors.groupingBy(
                        LogEntry::getService,
                        Collectors.counting()
                )
        );
    }
}
