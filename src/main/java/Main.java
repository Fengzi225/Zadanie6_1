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
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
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
                System.out.println("Błąd operacji na pliku.");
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

    // --- Metody walidujące (Commit6_1.2) ---

    public static String ReadAlbumNumber() throws IOException {
        while(true) {
            try {
                System.out.println("Podaj numer albumu: ");
                String albumNumber = scan.nextLine();
                if(albumNumber.isBlank())
                    throw new IllegalArgumentException("Numer albumu nie może być pusty.");
                if((new Service()).findStudentByAlbumNumber(albumNumber) != null)
                    throw new IllegalArgumentException("Student o podanym numerze albumu już istnieje.");
                return albumNumber;
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String ReadName() {
        while(true) {
            try {
                System.out.println("Podaj imię: ");
                String name = scan.nextLine();
                if(name.isBlank())
                    throw new IllegalArgumentException("Imię nie może być puste.");
                if(name.contains(" "))
                    throw new IllegalArgumentException("Imię nie może zawierać spacji.");
                return name;
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String ReadLastName() {
        while(true) {
            try {
                System.out.println("Podaj nazwisko: ");
                String lastName = scan.nextLine();
                if(lastName.isBlank())
                    throw new IllegalArgumentException("Nazwisko nie może być puste.");
                if(lastName.contains(" "))
                    throw new IllegalArgumentException("Nazwisko nie może zawierać spacji.");
                return lastName;
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static int ReadAge() {
        while(true) {
            try {
                System.out.println("Podaj wiek (16-100): ");
                int age = Integer.parseInt(scan.nextLine());
                if(age < 16 || age > 100)
                    throw new IllegalArgumentException("Niepoprawny wiek. Wiek musi być z przedziału 16-100.");
                return age;
            } catch(NumberFormatException e) {
                System.out.println("Oczekiwano liczby całkowitej.");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public static String ReadDate() {
        while(true) {
            try {
                System.out.println("Podaj datę urodzenia (YYYY-MM-DD): ");
                String dateText = scan.nextLine();
                if(!dateText.matches("\\d{4}-\\d{2}-\\d{2}"))
                    throw new IllegalArgumentException("Niepoprawny format daty. Wymagany format: YYYY-MM-DD.");
                LocalDate.parse(dateText);
                return dateText;
            } catch(DateTimeParseException e) {
                System.out.println("Niepoprawna data.");
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    // --- Opcje menu ---

    public static void exercise1() throws IOException, WrongStudentName {
        scan.nextLine();
        var albumNumber = ReadAlbumNumber();
        var name = ReadName();
        var lastName = ReadLastName();
        var age = ReadAge();
        var date = ReadDate();
        (new Service()).addStudent(new Student(albumNumber, name, lastName, age, date));
        System.out.println("Dodano studenta.");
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
        var lastName = ReadLastName();
        var age = ReadAge();
        var date = ReadDate();
        (new Service()).updateStudent(new Student(albumNumber, name, lastName, age, date));
        System.out.println("Zaktualizowano dane studenta.");
    }
}