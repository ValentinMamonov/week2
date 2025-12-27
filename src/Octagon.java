public class Octagon {

    private double innerRadius;

    // Конструктор по умолчанию
    public Octagon() {
        this.innerRadius = 0;
    }

    // Конструктор с параметром
    public Octagon(double innerRadius) {
        this.innerRadius = innerRadius;
    }

    // Сеттер
    public void setInnerRadius(double innerRadius) {
        this.innerRadius = innerRadius;
    }

    // Геттер
    public double getInnerRadius() {
        return innerRadius;
    }

    // Метод для вычисления периметра
    public double calculatePerimeter() {
        double a = innerRadius * Math.sqrt(2 - Math.sqrt(2));
        return 8 * a;
    }

    // Метод для вычисления площади
    public double calculateArea() {
        double a = innerRadius * Math.sqrt(2 - Math.sqrt(2));
        return 2 * (1 + Math.sqrt(2)) * Math.pow(a, 2);
    }
}
