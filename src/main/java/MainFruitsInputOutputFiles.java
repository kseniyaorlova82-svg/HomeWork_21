import java.io.*;
import java.util.TreeSet;

public class MainFruitsInputOutputFiles {

    public static void main(String[] args) {

        TreeSet<String> fruits = new TreeSet<>();

        // Task 1

        fillFruits(fruits);

        System.out.println(fruits);

        writeFruitsToFile(fruits);

        // Advanced

        fruits.clear();

        readNamesFromFile(fruits);

        System.out.println(fruits);
    }

    // Task 1


    private static void fillFruits(TreeSet<String> fruits) {

        InputStreamReader isr =
                new InputStreamReader(System.in);

        BufferedReader br =
                new BufferedReader(isr);

        while (true) {

            try {

                System.out.print("enter any fruit >>>>");

                String answer = br.readLine();

                fruits.add(answer);

                System.out.print("Do you want to continue? yes or no");

                answer = br.readLine();

                if (answer.equalsIgnoreCase("no")) {
                    br.close();
                    break;
                }

            } catch (IOException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // Task 1

    private static void writeFruitsToFile(TreeSet<String> fruits) {

        String home = System.getProperty("user.home");

        String folderPath =
                home + File.separator + "fruits";

        File fld = new File(folderPath);

        if (fld.exists() == false)
            fld.mkdirs();

        String filePath =
                folderPath + File.separator
                        + "myFavoriteFruits.txt";

        File fl = new File(filePath);

        try {

            if (fl.exists() == false)
                fl.createNewFile();

            FileWriter fw = new FileWriter(fl);

            BufferedWriter bw =
                    new BufferedWriter(fw);

            for (String fruit : fruits) {

                bw.write(fruit);

                bw.newLine();
            }

            bw.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // Advanced


    private static void readNamesFromFile(TreeSet<String> fruits) {

        String home = System.getProperty("user.home");

        String filePath =
                home + File.separator
                        + "fruits"
                        + File.separator
                        + "myFavoriteFruits.txt";

        File fl = new File(filePath);

        if (fl.exists() == false) {
            System.out.println("The file is not exists");
            return;
        }

        try {

            FileReader fr = new FileReader(fl);

            BufferedReader br =
                    new BufferedReader(fr);

            while (true) {

                String line = br.readLine();

                if (line == null)
                    break;

                fruits.add(line);
            }

            br.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
