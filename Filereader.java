package application;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Filereader {
    public static Sll<Student> uploadStudentsFromFile(File file) {
        Sll<Student> students = new Sll<>();

        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] data = line.split(",");

                String name = data[0].trim();
                int age = Integer.parseInt(data[1].trim());
                String id = data[2].trim();
                double avg = Double.parseDouble(data[3].trim());

                Student s = new Student(name, age, id, avg);
                students.addLast(s);
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + file.getAbsolutePath());
        }

        return students;
    }
}
