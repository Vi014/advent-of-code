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
                    /*for(int k = j + 1; k < line.length(); k++) {
                        if(line.charAt(k) == '#') {
                            int dist = i + k - j;
                            if(dist < input.size() && input.get(dist).charAt(j) == '#' && input.get(dist).charAt(k) == '#') squareCount++;
                        }
                    }*/

                    for(int k = i + 1; k < input.size(); k++) {
                        for(int l = 0; l < input.get(k).length(); l++) {
                            if(input.get(k).charAt(l) == '#') {
                                // i, k -> y-koordinata koja odgovara konkretnoj liniji
                                // j, l -> x-koordinata koja odgovara karakteru u liniji

                                // patern: racunamo offset izmedju prvog i drugog drva tj. razlika izmedju njihovih x i y koordinata
                                //         trece drvo - pocetna poz je poz prvog drveta, pa na nju sabiramo...
                                //                      na horizontalnu koord (x) dodajemo vertikalnu razliku, a na vertikalnu koord (y) dodajemo horizontalnu razliku puta -1
                                //         cetvrto drvo pocenta poz je poz treceg drva, pa na njega sabiramo raniji offset
                                int verticalDiff   = k - i;
                                int horizontalDiff = j - l;

                                int tree3x = j + verticalDiff;
                                int tree3y = i + horizontalDiff * -1;
                                int tree4x = tree3x + horizontalDiff;
                                int tree4y = tree3y + verticalDiff;

                                if(     tree3x >= 0 && tree3x < line.length() &&
                                        tree3y >= 0 && tree3y < input.size()  &&
                                        tree4x >= 0 && tree4x < line.length() &&
                                        tree4y >= 0 && tree4y < input.size()  &&
                                        input.get(tree3y).charAt(tree3x) == '#' && input.get(tree4y).charAt(tree4x) == '#'
                                )   squareCount++;
                            }
                        }
                    }
                }
            }
        }

        System.out.println(squareCount);
    }
}
