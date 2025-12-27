public class Person {

    private String name;
    private int age;

    // Конструктор без параметров
    public Person() {
        this.name = "Неизвестно";
        this.age = 0;
    }

    //Конструктор с параметрами
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Геттер для name
    public String getName() {
        return name;
    }

    // Сеттер для name
    public void setName(String name) {
        this.name = name;
    }

    // Геттер для age
    public int getAge() {
        return age;
    }

    // Сеттер для age
    public void setAge(int age) {
        this.age = age;
    }

    // Метод для вывода данных
    public void printInfo() {
        System.out.println("Имя: " + name + ", Возраст: " + age);
    }

}
