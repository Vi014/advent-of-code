import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        String input = Files.readAllLines(Path.of("../input")).getFirst();
        // String input = "roygbvroygbvroygbv";
        int distTraveled = 0;
        int[] colorCount = {0, 0, 0, 0, 0, 0};

        for(int i = 0; i < input.length(); i++) {
            colorCount[mapCharToNr(input.charAt(i))]++;
        }

        while(colorCount[0] != 0 || colorCount[1] != 0 || colorCount[2] != 0 || colorCount[3] != 0 || colorCount[4] != 0 || colorCount[5] != 0) {
            int currClr = distTraveled % 6;

            if(colorCount[currClr] != 0) {
                distTraveled += colorCount[currClr] * 6;
                colorCount[currClr] = 0;
            }
            else {
                int[] optArray = compOptimalArray(currClr);
                for(int i = 0; i < 6; i++) {
                    int nextClr = optArray[i];
                    if(colorCount[nextClr] != 0) {
                        colorCount[nextClr]--;
                        if(currClr < nextClr)
                            distTraveled += nextClr - currClr;
                        else
                            distTraveled += 6 - currClr + nextClr;
                        break;
                    }
                }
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

    static char mapNrToChar(int i) {
        if(i == 0) return 'r';
        if(i == 1) return 'o';
        if(i == 2) return 'y';
        if(i == 3) return 'g';
        if(i == 4) return 'b';
        if(i == 5) return 'v';
        return '0';
    }

    static int[] compOptimalArray(int i) {
        if(i == 0) return new int[] {5, 4, 3, 2, 1};
        if(i == 1) return new int[] {0, 5, 4, 3, 2};
        if(i == 2) return new int[] {1, 0, 5, 4, 3};
        if(i == 3) return new int[] {2, 1, 0, 5, 4};
        if(i == 4) return new int[] {3, 2, 1, 0, 5};
        if(i == 5) return new int[] {4, 3, 2, 1, 0};
        return new int[] {-1};
    }
}