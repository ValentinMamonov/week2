public class Author {
    private String name;
    private int birthYear;

    public Author(String name, int birthYear) {
        this.name = name;
        this.birthYear = birthYear;
    }

    // Геттеры
    public String getName() {
        return name;
    }

    public int getBirthYear() {
        return birthYear;
    }

    // Сеттеры
    public void setName(String name) {
        this.name = name;
    }

    public void setBirthYear(int birthYear) {
        this.birthYear = birthYear;
    }
}
