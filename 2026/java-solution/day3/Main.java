import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {

    static List<String> createGrid(String fileName){
        File fileObj = new File(fileName);
        List<String> grid = new ArrayList<>();
        try (Scanner input = new Scanner(fileObj)) {
            while (input.hasNextLine()) {
                String line = input.nextLine();
                grid.add(line);
            }
        } catch (FileNotFoundException err) {
            System.out.println("An error occured.");
            err.printStackTrace();
        }
        return grid;
    }

    static int countSquares(List<String> grid) {
        int numSquares = 0;
        for (int i = 0; i < grid.size(); i++) {
            for (int j = 0; j < grid.get(i).length(); j++) {
                // check if there is a top-left corner of a square
                // check for every row if there is a hash along that line
                // for each case, determine the distance between hashes
                if (grid.get(i).charAt(j) == '#' && j != grid.get(i).length() - 1) {
                    for (int k = j + 1; k < grid.get(i).length(); k++){
                        int distance = 0;
                        if (grid.get(i).charAt(k) == '#') {
                            distance += k - j;
                            int nextExpectedCorner = i + distance;
                            if (nextExpectedCorner >= grid.size()) {
                                continue;
                            }
                            if (grid.get(nextExpectedCorner).charAt(j) == '#' && grid.get(nextExpectedCorner).charAt(k) == '#') {
                                numSquares++;
                            }
                        }
                        distance = 0;
                    }
                }
            }
        }
        return numSquares;
    }

    public static void main(){
        String file = "input.txt";
        List<String> grid = createGrid(file);
        int numSquares = countSquares(grid);
        System.out.println(numSquares);
    }

}