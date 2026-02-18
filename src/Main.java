import java.io.File;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Укажите путь к файлу:");
            String path = sc.nextLine();

            File f = new File(path);
            FileReader fr = new FileReader(f);
            BufferedReader reader = new BufferedReader(fr);

            String name = "";
            String surname = "";
            String age = "";
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains("surname")) {
                    surname = line.substring(line.indexOf("=") + 1).trim();
                } else if (line.contains("name")) {
                    name = line.substring(line.indexOf("=") + 1).trim();
                } else if (line.contains("age")) {
                    age = line.substring(line.indexOf("=") + 1).trim();
                }
            }

            System.out.println("{");
            System.out.println(" \"name\": \"" + name + "\",");
            System.out.println(" \"surname\": \"" + surname + "\",");
            System.out.println(" \"age\": \"" + age + "\"");
            System.out.println("}");

            reader.close();
        }
    }
}