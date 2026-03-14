import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.io.File;

class Main{
    public static void main(String[] args)throws IOException {
        String filePath = "src\\application.log";
        LogReader reader = new LogReader();
        LogParser parser = new LogParser();
        LogAnalyzer analyzer = new LogAnalyzer();
        ReportGenerator reporter = new ReportGenerator();

        List<String> lines = reader.readFile(filePath);

        List<LogEntry> logs = new ArrayList<>();

        for (String line: lines){
             LogEntry log = parser.parse(line);
             logs.add(log);
        }

        Map<String, Long> levelState = analyzer.logLevelCount(logs);
        Map<String, Long> serviceState = analyzer.logServiceCount(logs);

        reporter.logLevelSummary(levelState);
        reporter.logServiceSummary(serviceState);

    }
}