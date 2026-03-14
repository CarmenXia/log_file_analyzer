import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class LogReader {
    public List<String> readFile(String filePath)throws IOException{
        List<String> lines = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filePath));

        String line;
        while ((line= reader.readLine())!=null){
            lines.add(line);
        }
        return lines;
    }

}
