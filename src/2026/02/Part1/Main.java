import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String input = Files.readAllLines(Path.of("../input")).getFirst();
        // String input = "obbvb";
        int distTraveled = 0;

        for(int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            int currClr = distTraveled % 6;
            int nextClr = mapCharToNr(c);

            if(currClr < nextClr) {
                distTraveled += nextClr - currClr;
            }
            else {
                distTraveled += 6 - currClr + nextClr;
            }
        }

        System.out.println(distTraveled);
    }

    static int mapCharToNr(char c) {
        if(c == 'r') return 0;
        if(c == 'o') return 1;
        if(c == 'y') return 2;
        if(c == 'g') return 3;
        if(c == 'b') return 4;
        if(c == 'v') return 5;
        return -1;
    }
}