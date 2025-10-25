package transport;

import java.util.List;
import java.util.Scanner;

/**
 * Головний клас програми для управління поїздами.
 * Підтримує різні типи потягів: PassengerTrain, FreightTrain, HighSpeedTrain.
 * Реалізує консольне меню для додавання, видалення, редагування вагонів,
 * сортування, пошуку та роботи з файлами.
 * <p>
 * Використано принципи ООП: успадкування, поліморфізм, інкапсуляцію.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "train_data.txt";

    public static void main(String[] args) {
        System.out.println("Оберіть тип потяга: 1-Passenger, 2-Freight, 3-HighSpeed");
        int trainType = readInt();
        scanner.nextLine();

        System.out.print("Назва потяга: ");
        String trainName = scanner.nextLine();

        // Створення потяга відповідного типу
        Train train;
        switch (trainType) {
            case 2 -> train = new FreightTrain(trainName);
            case 3 -> train = new HighSpeedTrain(trainName);
            default -> train = new PassengerTrain(trainName);
        }

        boolean running = true;
        while (running) {
            System.out.println("""
                    \nМЕНЮ:
                    1. Додати вагон
                    2. Видалити вагон
                    3. Редагувати вагон
                    4. Вивести всі вагони
                    5. Підрахувати статистику
                    6. Сортувати за комфортом
                    7. Пошук за пасажирами
                    8. Пошук за комфортом
                    9. Пошук за мін. багажем
                    10. Зберегти у файл
                    11. Завантажити з файлу
                    0. Вихід""");
            System.out.print("Вибір: ");
            int choice = readInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> addWagon(train);
                case 2 -> removeWagon(train);
                case 3 -> editWagon(train);
                case 4 -> System.out.println(train);
                case 5 -> showStatistics(train);
                case 6 -> {
                    train.sortByComfort();
                    System.out.println("Вагони відсортовано за комфортом:");
                    System.out.println(train);
                }
                case 7 -> searchByPassengerRange(train);
                case 8 -> searchByComfort(train);
                case 9 -> searchByMinBaggage(train);
                case 10 -> FileManager.saveTrainToFile(train, FILE_NAME);
                case 11 -> train = FileManager.loadTrainFromFile(FILE_NAME, train.getTrainName());
                case 0 -> {
                    running = false;
                    System.out.println("Програму завершено.");
                }
                default -> System.out.println("Невірний вибір.");
            }
        }
    }

    // ------------------ Методи введення чисел ------------------

    /** Читає ціле число з консолі */
    private static int readInt() {
        while (!scanner.hasNextInt()) scanner.next();
        return scanner.nextInt();
    }

    /** Читає число з плаваючою крапкою з консолі */
    private static double readDouble() {
        while (!scanner.hasNextDouble()) scanner.next();
        return scanner.nextDouble();
    }

    // ------------------ Методи роботи з вагоном ------------------

    /**
     * Додає вагон до потяга.
     * Перевіряє правила HighSpeedTrain, FreightTrain та PassengerTrain.
     *
     * @param train Потяг
     */
    private static void addWagon(Train train) {
        System.out.println("Додавання вагону");
        System.out.println("Оберіть тип вагону:");
        for (WagonType type : WagonType.values()) System.out.println("- " + type.name());
        System.out.print("Введіть тип: ");
        WagonType type = WagonType.valueOf(scanner.next().toUpperCase());

        System.out.print("Кількість пасажирів: ");
        int passengers = readInt();

        System.out.print("Вага багажу (кг): ");
        double baggage = readDouble();

        System.out.println("Рівень комфорту:");
        for (ComfortLevel level : ComfortLevel.values()) System.out.println("- " + level.name());
        System.out.print("Введіть рівень: ");
        ComfortLevel comfort = ComfortLevel.valueOf(scanner.next().toUpperCase());

        PassengerWagon wagon = new PassengerWagon(type, passengers, baggage, comfort);

        boolean added = train.addWagon(wagon);
        if (added) {
            System.out.println("Вагон успішно додано.");
        } else {
            System.out.println("Вагон не додано через порушення правил.");
        }
    }

    /**
     * Видаляє вагон за індексом.
     * @param train Потяг
     */
    private static void removeWagon(Train train) {
        System.out.println(train);
        System.out.print("Введіть індекс вагону для видалення: ");
        int index = readInt();
        train.removeWagon(index);
        System.out.println("Вагон видалено (якщо індекс коректний).");
    }

    /**
     * Редагує дані вагону за індексом.
     * @param train Потяг
     */
    private static void editWagon(Train train) {
        System.out.println(train);
        System.out.print("Введіть індекс вагону для редагування: ");
        int index = readInt();

        List<Wagon> wagons = train.getWagons();
        if (index < 0 || index >= wagons.size()) {
            System.out.println("Невірний індекс.");
            return;
        }

        Wagon w = wagons.get(index);
        if (w instanceof PassengerWagon pw) {
            System.out.print("Нове число пасажирів (поточне " + pw.getPassengers() + "): ");
            pw.setPassengers(readInt());

            System.out.print("Нова вага багажу (поточна " + pw.getBaggageWeight() + "): ");
            pw.setBaggageWeight(readDouble());

            System.out.println("Новий рівень комфорту:");
            for (ComfortLevel level : ComfortLevel.values()) System.out.println("- " + level.name());
            System.out.print("Введіть: ");
            pw.setComfortLevel(ComfortLevel.valueOf(scanner.next().toUpperCase()));

            System.out.println("Новий тип вагону:");
            for (WagonType type : WagonType.values()) System.out.println("- " + type.name());
            System.out.print("Введіть: ");
            pw.setWagonType(WagonType.valueOf(scanner.next().toUpperCase()));
        } else {
            System.out.print("Нова вага вантажу (поточна " + w.getBaggageWeight() + "): ");
            w.setBaggageWeight(readDouble());
        }

        System.out.println("Вагон оновлено.");
    }

    /** Виводить статистику по потягу */
    private static void showStatistics(Train train) {
        System.out.println("=== Статистика ===");
        System.out.println("Загальна кількість пасажирів: " + train.totalPassengers());
        System.out.println("Загальна вага багажу: " + train.totalBaggage());
        System.out.printf("Середня кількість пасажирів: %.2f%n", train.averagePassengers());

        Wagon mostLoaded = train.getMostLoaded();
        if (mostLoaded != null) System.out.println("Найзавантаженіший вагон: " + mostLoaded);

        Wagon mostComfortable = train.getMostComfortable();
        if (mostComfortable != null) System.out.println("Найкомфортніший вагон: " + mostComfortable);

        if (train instanceof FreightTrain ft) {
            System.out.println("Загальний тоннаж вантажу: " + ft.getTotalCargo() + " кг");
        }
    }

    /** Пошук вагонів за діапазоном пасажирів */
    private static void searchByPassengerRange(Train train) {
        System.out.print("Мінімум пасажирів: ");
        int min = readInt();
        System.out.print("Максимум пасажирів: ");
        int max = readInt();

        List<Wagon> results = train.findByPassengerRange(min, max);
        if (results.isEmpty()) System.out.println("Вагони не знайдено.");
        else results.forEach(System.out::println);
    }

    /** Пошук вагонів за комфортом */
    private static void searchByComfort(Train train) {
        System.out.println("Введіть рівень комфорту для пошуку:");
        for (ComfortLevel c : ComfortLevel.values()) System.out.println("- " + c.name());
        System.out.print("Введіть: ");
        ComfortLevel comfort = ComfortLevel.valueOf(scanner.next().toUpperCase());

        List<Wagon> results = train.searchByComfort(comfort);
        if (results.isEmpty()) System.out.println("Вагони не знайдено.");
        else results.forEach(System.out::println);
    }

    /** Пошук вагонів за мінімальною вагою багажу */
    private static void searchByMinBaggage(Train train) {
        System.out.print("Мінімальна вага багажу: ");
        double min = readDouble();

        List<Wagon> results = train.searchByMinBaggage(min);
        if (results.isEmpty()) System.out.println("Вагони не знайдено.");
        else results.forEach(System.out::println);
    }
}
