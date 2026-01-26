import java.io.IOException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Service service = new Service();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Dodaj studenta");
            System.out.println("2. Wyświetl studentów");
            System.out.println("3. Usuń studenta");
            System.out.println("0. Wyjście \n");

int choice = sc.nextInt();
sc.nextLine();

try {
    switch (choice) {
        case 1:
            System.out.print("Imię i nazwisko: ");
            String name = sc.nextLine();
            System.out.print("Wiek: ");
            int age = sc.nextInt();
            sc.nextLine();
            System.out.print("Data urodzenia: ");
            String birth = sc.nextLine();

            service.addStudent(new Student(name, age, birth));
            break;

        case 2:
            System.out.println("Lista studentów:");
            System.out.println("----------------");
            for (Student s : service.getStudents()) {
                System.out.println(s);
            }
            break;

        case 3:
            System.out.print("Podaj imię i nazwisko studenta do usunięcia: ");
            String nameToRemove = sc.nextLine();
            service.removeStudent(nameToRemove);
            break;
        case 0:
            System.out.println("Koniec programu.");
            System.exit(0);
    }
            } catch (IOException e) {
            System.out.println("Błąd pliku!");
    }
}
}
}
