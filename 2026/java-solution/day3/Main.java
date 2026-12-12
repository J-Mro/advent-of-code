import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.ArrayList;

public class Main {

    static Array<String> createGrid(String fileName){
        // if find hash, count no. of . before reaching the next one
        // if no hash, or no proceeding hash, continue
        // then, at each i the hash was found, count number of . at that position for each row
        // if the no. . down === no . across && the next line has a # in BOTH positions, you have a square
        // do this every time you find a hash
        File fileObj = new File(fileName);
        ArrayList<String> grid = new ArrayList<String>;
        try (Scanner input = new Scanner(fileObj)) {
            while (input.hasNextLine()) {
                Array<String> line = instructions.nextLine();
                grid.add(line);
            }
            System.out.println(grid);
        } catch (err) {
            System.out.println("An error occured.");
            err.printStackTrace();
        }
    }

    static int countSquares(Array<String> grid) {
        for (int i = 0; i < grid.length; i++){
            // array of hash positions that could be top left corners
            ArrayList<int> leftCornerPositions = new ArrayList<int>;
            for (int j = 0; j < grid[i].length; j++) {
                // check if there is a top-left corner of a square
                // check for every row if there is a hash along that line
                // for each case, determine the distance between hashes
                if (grid[i].charAt(j) == '#' && j != grid[i].length - 1) {
                    for (int k = j + 1; k < grid[i].length; k++){
                        int distance = 0;
                        if (grid[i].charAt(k) == '#') {
                            ditance += k - j;
                        }
                    }

                }
                for (int k = 0; k < leftCornerPositions.length; k++) {

                }
            }
        }
    }

    public static void main(){

        return;
    }

}