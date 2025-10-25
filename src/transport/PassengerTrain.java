package transport;

/**
 * Клас PassengerTrain представляє пасажирський потяг.
 * Використовує успадкування від Train.
 * Можна додавати лише пасажирські вагони (PassengerWagon).
 */
class PassengerTrain extends Train {

    /**
     * Конструктор PassengerTrain.
     *
     * @param trainName Назва потяга
     */
    public PassengerTrain(String trainName) {
        super(trainName);
    }

    /**
     * Додає вагон до потяга.
     * Дозволяє додавати лише пасажирські вагони.
     *
     * @param wagon Об'єкт вагону
     * @return true, якщо вагон додано, false — якщо не додано
     */
    @Override
    public boolean addWagon(Wagon wagon) {
        if (wagon instanceof PassengerWagon) {
            super.addWagon(wagon);
            System.out.println("Вагон успішно додано.");
            return true;
        } else {
            System.out.println("Можна додавати тільки пасажирські вагони.");
            return false;
        }
    }
}

/**
 * Клас FreightTrain представляє вантажний потяг.
 * Використовує успадкування від Train.
 * Не дозволяє додавати пасажирські вагони.
 * Зберігає сумарну вагу вантажу.
 */
class FreightTrain extends Train {
    private double totalCargo = 0.0; // Сумарна вага вантажу

    /**
     * Конструктор FreightTrain.
     *
     * @param trainName Назва потяга
     */
    public FreightTrain(String trainName) {
        super(trainName);
    }

    /**
     * Додає вагон до вантажного потяга.
     * Підраховує сумарну вагу вантажу.
     *
     * @param wagon Об'єкт вагону
     * @return true, якщо вагон додано, false — якщо не додано
     */
    @Override
    public boolean addWagon(Wagon wagon) {
        if (!(wagon instanceof PassengerWagon)) {
            super.addWagon(wagon);
            totalCargo += wagon.getBaggageWeight();
            System.out.println("Вагон успішно додано.");
            return true;
        } else {
            System.out.println("Вантажний потяг не може мати пасажирські вагони.");
            return false;
        }
    }

    /**
     * Повертає сумарну вагу вантажу у потязі.
     *
     * @return загальна вага вантажу
     */
    public double getTotalCargo() {
        return totalCargo;
    }
}

/**
 * Клас HighSpeedTrain представляє високошвидкісний пасажирський потяг.
 * Використовує успадкування від PassengerTrain.
 * Обмежує максимальну кількість вагонів і мінімальний рівень комфорту.
 */
class HighSpeedTrain extends PassengerTrain {
    private static final ComfortLevel MIN_COMFORT = ComfortLevel.HIGH; // Мінімальний комфорт
    private static final int MAX_WAGONS = 5; // Максимальна кількість вагонів

    /**
     * Конструктор HighSpeedTrain.
     *
     * @param trainName Назва потяга
     */
    public HighSpeedTrain(String trainName) {
        super(trainName);
    }

    /**
     * Додає вагон до високошвидкісного потяга.
     * Перевіряє обмеження: лише пасажирські вагони, комфорт HIGH або вище,
     * максимальна кількість вагонів.
     *
     * @param wagon Об'єкт вагону
     * @return true, якщо вагон додано, false — якщо не додано
     */
    @Override
    public boolean addWagon(Wagon wagon) {
        if (!(wagon instanceof PassengerWagon)) {
            System.out.println("Високошвидкісний потяг може мати лише пасажирські вагони.");
            return false;
        }

        if (wagon.getComfortLevel().ordinal() < MIN_COMFORT.ordinal()) {
            System.out.println("Високошвидкісний потяг допускає лише вагони з комфортом HIGH або вище.");
            return false;
        }

        if (getWagons().size() >= MAX_WAGONS) {
            System.out.println("Досягнуто максимальну кількість вагонів для високошвидкісного потяга (" + MAX_WAGONS + ").");
            return false;
        }

        super.addWagon(wagon);
        return true;
    }
}
