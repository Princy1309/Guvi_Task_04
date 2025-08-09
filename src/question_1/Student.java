package question_1;

public class Student {
    private int rollNo;
    private String name;
    private int age;
    private String course;

    public Student(int rollNo, String name, int age, String course)
            throws AgeNotWithinRangeException, NameNotValidException {
        if (!isValidName(name)) {
            throw new NameNotValidException("Name contains invalid characters: \"" + name + "\". Use only letters and spaces.");
        }
        if (age < 15 || age > 21) {
            throw new AgeNotWithinRangeException("Age " + age + " is not between 15 and 21.");
        }
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    private boolean isValidName(String name) {
        // allow uppercase /lowercase letters and spaces only
        return name != null && name.matches("[A-Za-z ]+");
    }

    @Override
    public String toString() {
        return "Student{rollNo=" + rollNo + ", name='" + name + "', age=" + age + ", course='" + course + "'}";
    }

    
}