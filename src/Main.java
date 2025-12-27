import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        //1.1
        System.out.println("------------------------------------------------");
        Person Connor = new Person();
        Person Violet = new Person("Violet", 17);
        Connor.printInfo();
        Violet.printInfo();
        Connor.setAge(20);
        Connor.setName("Connor");
        Connor.printInfo();

        //1.2
        System.out.println("------------------------------------------------");
        Octagon oct = new Octagon();
        oct.setInnerRadius(10);
        System.out.println("Внутренний радиус: " + oct.getInnerRadius());
        System.out.println("Периметр: " + oct.calculatePerimeter());
        System.out.println("Площадь: " + oct.calculateArea());

        //2.1
        System.out.println("------------------------------------------------");
        Student s1 = new Student("Lace", LocalDate.of(2004, 5, 12), "24ИС1б", 10101, 4.9);
        Student s2 = new Student("Garmond", LocalDate.of(2003, 10, 3), "24ИБ1б", 10102, 4.3);
        Student s3 = new Student("Zaza", LocalDate.of(2005, 1, 20), "24ИД1б", 20111, 5.0);

        System.out.println(s1.getInfo());
        System.out.println();
        System.out.println(s2.getInfo());
        System.out.println();
        System.out.println(s3.getInfo());


        //2.2
        System.out.println("------------------------------------------------");
        BankAccount acc = new BankAccount("BANK12345678", 1000.0);

        System.out.println(acc.printInfo());

        acc.deposit(500);
        System.out.println(acc.printInfo());
        acc.withdraw(300);
        System.out.println(acc.printInfo());
        acc.withdraw(2000);
        System.out.println(acc.printInfo());

        //3.1
        System.out.println("------------------------------------------------");
        Author dostoevsky = new Author("Федор Достоевкий", 1821);
        Book book1 = new Book("Преступление и наказание", dostoevsky);
        System.out.println(book1.getAuthor().getName());

        //3.2
        System.out.println("------------------------------------------------");
        Engine engine = new Engine(150);
        Car car = new Car("Toyota Camry", engine);

        Passenger p1 = new Passenger("Shakra");
        Passenger p2 = new Passenger("Grindle");
        Passenger p3 = new Passenger("Sherma");

        car.printInfo();

        car.addPassenger(p1);
        car.addPassenger(p2);
        car.addPassenger(p3);

        car.printInfo();

        car.removePassenger(p2);
        car.addPassenger(p3);

        car.printInfo();

    }
}