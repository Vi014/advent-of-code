import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(Path.of("../input"));
        Map<Integer, Integer> values = new HashMap<>();

        for(String line : input) {
            int id = Integer.parseInt(line);
            Integer curr = values.putIfAbsent(id, 1);
            if(curr != null) {
                values.put(id, ++curr);
            }
        }

        int highestId = 1, highestCount = 0;
        int res = 1;

        for(int i = 0; i < 3; i++) {
            for(int itemId : values.keySet()) {
                if(values.get(itemId) > highestCount) {
                    highestId = itemId;
                    highestCount = values.get(itemId);
                }
            }
            res *= highestId;
            values.remove(highestId);
            highestCount = 0;
        }

        System.out.println(res);
    }
}