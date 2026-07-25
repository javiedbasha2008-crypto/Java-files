import java.util.ArrayList;
import java.util.List;

// Generic Class restricted to subclasses of java.lang.Number
class DataContainer<T extends Number> {
    private List<T> items = new ArrayList<>();

    public void add(T item) {
        items.add(item);
    }

    public T get(int index) {
        return items.get(index);
    }

    // Generic computation method
    public double calculateSum() {
        double sum = 0.0;
        for (T item : items) {
            sum += item.doubleValue();
        }
        return sum;
    }

    public void display() {
        System.out.println("Container Contents: " + items);
    }
}

public class GenericContainerDemo {
    public static void main(String[] args) {
        // Integer Container
        DataContainer<Integer> intContainer = new DataContainer<>();
        intContainer.add(10);
        intContainer.add(20);
        intContainer.add(30);
        intContainer.display();
        System.out.println("Integer Sum: " + intContainer.calculateSum());

        // Double Container
        DataContainer<Double> doubleContainer = new DataContainer<>();
        doubleContainer.add(5.5);
        doubleContainer.add(10.5);
        doubleContainer.display();
        System.out.println("Double Sum: " + doubleContainer.calculateSum());
    }
}