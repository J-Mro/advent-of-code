import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Scanner;
import java.util.Map;
import java.util.stream.Collectors;


public class Main{

    static void getIdCounts(String fileName, Map<String, Integer> ids) {
        ;
        File myObj = new File(fileName);

        try (Scanner file = new Scanner(myObj)) {
            // read the file, skip to the next line, read the previous one
            while (file.hasNextLine()) {
                String data = file.nextLine();
                // if count is null, key does not exist
                Integer count = ids.get(data);
                if (count != null){
                    count++;
                } else {
                    count = 1;
                }
                ids.put(data, count);
            }
        } catch (FileNotFoundException error) {
            System.out.println("An error occured.");
            error.printStackTrace();
        }
    }

    static int getTopThreeIds(Map<String, Integer> ids){
        Map<String, Integer> idsDesc = ids.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        int product = 1;
        int limit = 0;
        for (Map.Entry<String, Integer> id : idsDesc.entrySet()){
            System.out.println(id.getKey()+ ": "+id.getValue());
            System.out.println(id.getKey());
            product *= Integer.parseInt(id.getKey());
            limit++;
            if (limit > 2) break;
        }

        return product;

    }

    static int getProductBottomThreeIds(Map<String, Integer> ids){
        Map<String, Integer> idsDesc = ids.entrySet()
                .stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue())
                .collect(Collectors.toMap(
                        Map.Entry::getKey,
                        Map.Entry::getValue,
                        (e1, e2) -> e1,
                        LinkedHashMap::new
                ));

        int product = 1;
        int limit = 0;
        for (Map.Entry<String, Integer> id : idsDesc.entrySet()){
            System.out.println(id.getKey()+ ": "+id.getValue());
            System.out.println(id.getKey());
            product *= Integer.parseInt(id.getKey());
            limit++;
            if (limit > 2) break;
        }

        return product;

    }

    public static void main(){
        String fileName = "./test-data.txt";
        Map<String, Integer> ids = new HashMap<>();
        getIdCounts(fileName, ids);
        // change below to getTopThreeIds to show part 1 soln
        System.out.println(getProductBottomThreeIds(ids));
        
    }


}