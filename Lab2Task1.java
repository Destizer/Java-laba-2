public class Lab2Task1 {
    public static void main(String[] args) {
        Car firstCar = new Car("Лада", "Веста", 2021);
        Car secondCar = new Car("Тойота", "Королла", 2018);
        Car defaultCar = new Car();

        firstCar.displayInfo();
        secondCar.displayInfo();
        defaultCar.displayInfo();
    }
}

class Car {
    private final String brand;
    private final String model;
    private final int year;

    // Конструктор без параметров использует заранее заданные данные.
    public Car() {
        this("Лада", "Гранта", 2024);
    }

    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void displayInfo() {
        System.out.printf("Марка: %s, модель: %s, год выпуска: %d%n", brand, model, year);
    }
}
