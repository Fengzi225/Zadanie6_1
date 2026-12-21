public class Student {

    private String albumNumber;
    private String firstName;
    private String lastName;
    private int Age;
    private String Date;

    public Student(String albumNumber, String firstName, String lastName, int age, String date) {
        this.albumNumber = albumNumber;
        this.firstName = firstName;
        this.lastName = lastName;
        this.Age = age;
        this.Date = date;
    }

    public String getAlbumNumber() { return albumNumber; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int GetAge() { return Age; }
    public String GetDate() { return Date; }

    public String ToString() {
        return albumNumber + ";" + firstName + ";" + lastName + ";" + Age + ";" + Date;
    }

    public static Student Parse(String str) {
        String[] data = str.split(";", -1);
        if (data.length != 5) {
            return new Student("ERR", "Parse", "Error", -1, "");
        }
        return new Student(data[0], data[1], data[2], Integer.parseInt(data[3]), data[4]);
    }
}