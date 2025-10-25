package transport;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Клас Train представляє базовий потяг.
 * Містить список вагонів та методи для роботи з ними:
 * додавання, видалення, сортування, пошук та статистика.
 */
public class Train {
    protected final String trainName;
    protected final List<Wagon> wagons = new ArrayList<>();

    /** Конструктор потяга з назвою */
    public Train(String trainName) {
        this.trainName = trainName;
    }

    public String getTrainName() { return trainName; }

    /**
     * Додає вагон у потяг.
     * Для специфічних потягів метод перевизначається.
     * @param wagon вагон
     * @return boolean true, якщо вагон додано
     */
    public boolean addWagon(Wagon wagon) {
        wagons.add(wagon);
        return false; // У базовому класі завжди false
    }

    /** Видаляє вагон за індексом */
    public void removeWagon(int index) {
        if (index >= 0 && index < wagons.size()) wagons.remove(index);
    }

    /** Повертає список вагонів */
    public List<Wagon> getWagons() { return wagons; }

    /** Загальна кількість пасажирів у потязі */
    public int totalPassengers() { return wagons.stream().mapToInt(Wagon::getPassengers).sum(); }

    /** Загальна вага багажу */
    public double totalBaggage() { return wagons.stream().mapToDouble(Wagon::getBaggageWeight).sum(); }

    /** Середня кількість пасажирів у вагонах */
    public double averagePassengers() {
        return wagons.isEmpty() ? 0.0 : (double) totalPassengers() / wagons.size();
    }

    /** Найзавантаженіший вагон */
    public Wagon getMostLoaded() {
        return wagons.stream().max(Comparator.comparingInt(Wagon::getPassengers)).orElse(null);
    }

    /** Найкомфортніший вагон */
    public Wagon getMostComfortable() {
        return wagons.stream().max(Comparator.comparingInt(w -> w.getComfortLevel().ordinal())).orElse(null);
    }

    /** Пошук вагонів за комфортом */
    public List<Wagon> searchByComfort(ComfortLevel level) {
        return wagons.stream().filter(w -> w.getComfortLevel() == level).collect(Collectors.toList());
    }

    /** Пошук вагонів за мінімальною вагою багажу */
    public List<Wagon> searchByMinBaggage(double minWeight) {
        return wagons.stream().filter(w -> w.getBaggageWeight() >= minWeight).collect(Collectors.toList());
    }

    /** Пошук вагонів за діапазоном пасажирів */
    public List<Wagon> findByPassengerRange(int min, int max) {
        return wagons.stream()
                .filter(w -> w.getPassengers() >= min && w.getPassengers() <= max)
                .collect(Collectors.toList());
    }

    /** Сортування вагонів за комфортом */
    public void sortByComfort() {
        wagons.sort(Comparator.comparingInt(w -> w.getComfortLevel().ordinal()));
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Train: " + trainName + "\n");
        for (int i = 0; i < wagons.size(); i++) sb.append(String.format("[%d] %s%n", i, wagons.get(i)));
        return sb.toString();
    }
}
