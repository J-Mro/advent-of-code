import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class Main{

    static void calculateTotalDistance(String fileName, Map<Character, Integer> positions) {
        int distance = 0;
        System.out.println("Initial distance: " + distance);
        File obj = new File(fileName);
        try (Scanner instructions = new Scanner(obj)) {
            while (instructions.hasNextLine()) {
                String line = instructions.nextLine();
                System.out.println(line);
                for (int i = 0; i < line.length(); i++) {
                    char currentChar = line.charAt(i);
                    System.out.println(currentChar);
                    int change = 0;
                    if (i == 0) {
                        switch (line.charAt(i)) {
                            // refactor: distance += positions.get(line.charAt(i));
                            case 'r':
                                // if the starting point is 'r' we must consider it goes a full cycle on the first instruction
                                change += 6;
                                break;
                            case 'o':
                                change += 1;
                                break;
                            case 'y':
                                change += 2;
                                break;
                            case 'g':
                                change += 3;
                                break;
                            case 'b':
                                change += 4;
                                break;
                            case 'v':
                                change += 5;
                                break;
                        }
                        distance += change;
                        System.out.println("Step 0: change = " + change);
                    } else {
                        char previousChar = line.charAt(i-1);
                        int positionDiff = positions.get(currentChar) - positions.get(previousChar);
                        System.out.println("positionDiff: " + positionDiff);
                        if (positionDiff < 0) {
                            // case -1 (goes through pattern again)
                            // add 1 to account for an extra step
                            System.out.println("case < 0");
                            change += positions.get('v') - positions.get(previousChar) + positions.get(currentChar) + 1;
                        } else if (positionDiff == 0) {
                            // case 0 (does one complete cycle, +5)
                            System.out.println("case 0");
                            change += 6;

                        } else {
                            // case +1 (is within current cycle)
                                System.out.println("case > 0");
                                change += positions.get(currentChar) - positions.get(previousChar);

                        }
                        distance += change;
                        System.out.println("Step" + " " + i + " change = " + change);
                        change = 0;
                    }

                }
                System.out.println(distance);
                distance = 0;
                System.out.println("=======================");
            }
        } catch (FileNotFoundException error) {
            System.out.println("An error occurred.");
            error.printStackTrace();
        }
    }

    static Map<Character, Integer> createPositionMap(){
        Map<Character, Integer> positions = new HashMap<>();
        positions.put('r', 0);
        positions.put('o', 1);
        positions.put('y', 2);
        positions.put('g', 3);
        positions.put('b', 4);
        positions.put('v', 5);

        return positions;
    }

    public static void main(){
    String fileName = "./input.txt";
    Map<Character, Integer> positions = createPositionMap();
    calculateTotalDistance(fileName, positions);
    }
}