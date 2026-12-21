/*
Program sprawdza poprawność wpisywanego imienia. W przypadku wystąpienia spacji w imieniu, funkcja wyrzuca zdefiniowany wyjątek WrongStudentName, który jest wyłapywany w pętli głównej Commit6_0.
Poniższe zadania będą się sprowadzały do modyfikacji bazowego kodu. Proces modyfikacji ogólnie może wyglądać następująco:
• Ustalenie jaki błąd chcę się sprawdzić i wyłapać.
• Decyzja, czy użyje się własnej klasy wyjątku, czy wykorzysta już istniejące (np. Exception, IOException).
• Napisanie kodu sprawdzającego daną funkcjonalność. W przypadku warunku błędu wyrzucany będzie wyjątek: throw new WrongStudentName().
• W definicji funkcji, która zawiera kod wyrzucania wyjątku dopisuje się daną nazwę wyjątku, np. public static String ReadName() throws WrongStudentName.
• We wszystkich funkcjach, które wywołują powyższą funkcję także należy dopisać, że one wyrzucają ten wyjątek – inaczej program się nie skompiluje.
• W pętli głównej, w main’ie, w zdefiniowanym już try-catch dopisuje się Nazwę wyjątku i go obsługuje, np. wypisuje w konsoli co się stało.
*/

//Commit6_1. Na podstawie analogii do wyjątku WrongStudentName utwórz i obsłuż wyjątki WrongAge oraz WrongDateOfBirth. 
//Niepoprawny wiek – gdy jest mniejszy od 0 lub większy niż 100. Niepoprawna data urodzenia – gdy nie jest zapisana w formacie DD-MM-YYYY, np. 28-02-2023.

import java.io.IOException;
import java.util.Scanner;

class WrongStudentName extends Exception { }

class Main {
    public static Scanner scan = new Scanner(System.in);

    public static void main(String[] args) {
        while(true) {
            try {
                int ex = menu();
                switch(ex) {
                    case 1: exercise1(); break;
                    case 2: exercise2(); break;
                    case 3: exercise3(); break;
                    case 4: exercise4(); break;
                    case 5: exercise5(); break;
                    default: return;
                }
            } catch(IOException e) {

            } catch(WrongStudentName e) {
                System.out.println("Błędne imię studenta!");
            }
        }
    }

    public static int menu() {
        System.out.println("Wciśnij:");
        System.out.println("1 - aby dodać studenta");
        System.out.println("2 - aby wypisać wszystkich studentów");
        System.out.println("3 - aby wyszukać studenta po numerze albumu");
        System.out.println("4 - aby usunąć studenta po numerze albumu");
        System.out.println("5 - aby zaktualizować dane studenta po numerze albumu");
        System.out.println("0 - aby wyjść z programu");
        return scan.nextInt();
    }

    public static String ReadName() throws WrongStudentName {
        System.out.println("Podaj imię: ");
        String name = scan.nextLine();
        if(name.contains(" "))
            throw new WrongStudentName();

        return name;
    }

    public static void exercise1() throws IOException, WrongStudentName {
        scan.nextLine();
        System.out.println("Podaj numer albumu: ");
        var albumNumber = scan.nextLine();
        var name = ReadName();
        System.out.println("Podaj nazwisko: ");
        var lastName = scan.nextLine();
        System.out.println("Podaj wiek: ");
        var age = scan.nextInt();
        scan.nextLine();
        System.out.println("Podaj datę urodzenia YYYY-MM-DD");
        var date = scan.nextLine();
        if(!(new Service()).addStudent(new Student(albumNumber, name, lastName, age, date))) {
            System.out.println("Student o podanym numerze albumu już istnieje!");
        }
    }

    public static void exercise2() throws IOException {
        var students = (new Service()).getStudents();
        for(Student current : students) {
            System.out.println(current.ToString());
        }
    }

    public static void exercise3() throws IOException {
        scan.nextLine();
        System.out.println("Podaj numer albumu: ");
        var albumNumber = scan.nextLine();
        var wanted = (new Service()).findStudentByAlbumNumber(albumNumber);
        if(wanted == null)
            System.out.println("Nie znaleziono...");
        else {
            System.out.println("Znaleziono: ");
            System.out.println(wanted.ToString());
        }
    }

    public static void exercise4() throws IOException {
        scan.nextLine();
        System.out.println("Podaj numer albumu do usunięcia: ");
        var albumNumber = scan.nextLine();
        if((new Service()).removeStudentByAlbumNumber(albumNumber))
            System.out.println("Usunięto studenta.");
        else
            System.out.println("Nie znaleziono...");
    }

    public static void exercise5() throws IOException, WrongStudentName {
        scan.nextLine();
        System.out.println("Podaj numer albumu do aktualizacji: ");
        var albumNumber = scan.nextLine();
        if((new Service()).findStudentByAlbumNumber(albumNumber) == null) {
            System.out.println("Nie znaleziono...");
            return;
        }
        var name = ReadName();
        System.out.println("Podaj nowe nazwisko: ");
        var lastName = scan.nextLine();
        System.out.println("Podaj nowy wiek: ");
        var age = scan.nextInt();
        scan.nextLine();
        System.out.println("Podaj nową datę urodzenia YYYY-MM-DD");
        var date = scan.nextLine();
        (new Service()).updateStudent(new Student(albumNumber, name, lastName, age, date));
        System.out.println("Zaktualizowano dane studenta.");
    }
}
