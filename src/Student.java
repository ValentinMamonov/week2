import java.time.LocalDate;
import java.time.Period;

public class Student {

    private String name;
    private LocalDate birthDate;
    private String group;
    private int studentId;
    private double averageScore;

    public Student(String name, LocalDate birthDate, String group, int studentId, double averageScore) {
        this.name = name;
        this.birthDate = birthDate;
        this.group = group;
        this.studentId = studentId;
        this.averageScore = averageScore;
    }

    //  Геттеры и сеттеры
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public String getGroup() {
        return group;
    }

    public void setGroup(String group) {
        this.group = group;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public double getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(double averageScore) {
        this.averageScore = averageScore;
    }

    //  Методы

    // Возраст студента в полных годах
    public int getAge() {
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    // Отличник ли студент
    public boolean isExcellentStudent() {
        return averageScore >= 4.8;
    }

    // Удобный вывод информации
    public String getInfo() {
        return "Студент: " + name +
                "\nДата рождения: " + birthDate +
                "\nВозраст: " + getAge() +
                "\nГруппа: " + group +
                "\nID: " + studentId +
                "\nСредний балл: " + averageScore +
                "\nОтличник: " + (isExcellentStudent() ? "Да" : "Нет");
    }
}
