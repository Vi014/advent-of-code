import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class Main {
    public static void main(String[] args) throws IOException {
        List<String> input = Files.readAllLines(Path.of("../input"));
        int squareCount = 0;

        for(int i = 0; i < input.size() - 1; i++) {
            String line = input.get(i);

            for(int j = 0; j < line.length() - 1; j++) {
                if(line.charAt(j) == '#') {
                    for(int k = j + 1; k < line.length(); k++) {
                        if(line.charAt(k) == '#') {
                            //System.out.println(i + "," + j + " : " + i + "," + k);
                            /* for(int l = i + 1; l < input.size(); l++) {
                                if(input.get(l).charAt(j) == '#' && input.get(l).charAt(k) == '#') {
                                    squareCount++;
                                    System.out.println(i + "," + j + " : " + i + "," + k + " : " + l + "," + j + " : " + l + "," + k);
                                }
                            } */
                            int dist = i + k - j;
                            if(dist < input.size() && input.get(dist).charAt(j) == '#' && input.get(dist).charAt(k) == '#') squareCount++;
                        }
                    }
                }
            }
        }

        System.out.println(squareCount);
    }
}
