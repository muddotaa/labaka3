import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Клас Car представляє автомобіль з основними характеристиками.
 */
public class Car implements Comparable<Car> {

    private String brand;
    private String model;
    private int year;
    private double price;
    private String color;
    private int mileage;

    /**
     * Конструктор класу Car.
     */
    public Car(String brand, String model, int year,
               double price, String color, int mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.color = color;
        this.mileage = mileage;
    }

    /**
     * Порівняння автомобілів за ціною (за зростанням).
     */
    @Override
    public int compareTo(Car other) {
        return Double.compare(this.price, other.price);
    }

    /**
     * Перевизначення equals для перевірки ідентичності об'єктів.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Car)) {
            return false;
        }

        Car car = (Car) obj;
        return year == car.year
                && Double.compare(price, car.price) == 0
                && mileage == car.mileage
                && Objects.equals(brand, car.brand)
                && Objects.equals(model, car.model)
                && Objects.equals(color, car.color);
    }

    /**
     * Перевизначення hashCode.
     */
    @Override
    public int hashCode() {
        return Objects.hash(brand, model, year, price, color, mileage);
    }

    /**
     * Текстове представлення об'єкта.
     */
    @Override
    public String toString() {
        return String.format(
                "Car{brand='%s', model='%s', year=%d, price=%.2f, color='%s', mileage=%d}",
                brand, model, year, price, color, mileage
        );
    }

    /**
     * Виконавчий метод програми.
     */
    public static void main(String[] args) {

        // Створення масиву автомобілів
        Car[] cars = {
                new Car("Toyota", "Camry", 2020, 25000, "White", 30000),
                new Car("BMW", "X5", 2018, 42000, "Black", 50000),
                new Car("Audi", "A6", 2021, 38000, "Gray", 20000),
                new Car("Honda", "Accord", 2019, 23000, "Blue", 40000),
                new Car("Tesla", "Model 3", 2022, 45000, "Red", 10000)
        };

        // Сортування за ціною (зростання)
        Arrays.sort(cars);
        System.out.println("Сортування за ціною (зростання):");
        Arrays.stream(cars).forEach(System.out::println);

        // Сортування за роком випуску (спадання)
        Arrays.sort(cars, Comparator.comparingInt(Car::year).reversed());
        System.out.println("\nСортування за роком випуску (спадання):");
        Arrays.stream(cars).forEach(System.out::println);

        // Заданий автомобіль для пошуку
        Car targetCar = new Car(
                "Audi", "A6", 2021, 38000, "Gray", 20000
        );

        // Пошук ідентичного об'єкта
        boolean found = false;
        for (Car car : cars) {
            if (car.equals(targetCar)) {
                found = true;
                System.out.println("\nЗнайдено ідентичний автомобіль:");
                System.out.println(car);
                break;
            }
        }

        if (!found) {
            System.out.println("\nІдентичний автомобіль не знайдено.");
        }
    }

    /**
     * Геттер року випуску (для Comparator).
     */
    public int year() {
        return year;
    }
}
