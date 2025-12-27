public class Car {
    private String model;
    private Engine engine;
    private Passenger passenger1;
    private Passenger passenger2;

    // Конструктор
    public Car(String model, Engine engine) {
        this.model = model;
        this.engine = engine;
    }

    // Добавление пассажира
    public void addPassenger(Passenger passenger) {
        if (passenger1 == null)
            passenger1 = passenger;
        else if (passenger2 == null)
            passenger2 = passenger;
        else
            System.out.println("Мест нет! Нельзя добавить пассажира.");
    }

    // Удаление пассажира
    public void removePassenger(Passenger passenger) {
        if (passenger1 == passenger)
            passenger1 = null;
        else if (passenger2 == passenger)
            passenger2 = null;
        else
            System.out.println("Такого пассажира в машине нет.");
    }

    // Вывод информации
    public void printInfo() {
        System.out.println("\n===== Информация об автомобиле =====");
        System.out.println("Модель: " + model);
        System.out.println(engine);
        System.out.println("Пассажир 1: " + (passenger1 != null ? passenger1.getName() : "свободно"));
        System.out.println("Пассажир 2: " + (passenger2 != null ? passenger2.getName() : "свободно"));
        System.out.println("====================================\n");
    }
}