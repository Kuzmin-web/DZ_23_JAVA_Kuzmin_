import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Укажите путь к файлу:");
            String path = sc.nextLine();

            File f = new File(path);
            Scanner fs = new Scanner(f);

            String name = "";
            String surname = "";
            String age = "";

            while (fs.hasNextLine()) {
                String s = fs.nextLine();
                String[] p = s.split("=");

                if (s.contains("surname")) {
                    surname = p[1].trim();
                } else if (s.contains("name")) {
                    name = p[1].trim();
                } else if (s.contains("age")) {
                    age = p[1].trim();
                }
            }

            System.out.println("{");
            System.out.println(" \"name\": " + name + ",");
            System.out.println(" \"surname\": " + surname + ",");
            System.out.println(" \"age\": " + age);
            System.out.println("}");

            fs.close();
        }
    }
}