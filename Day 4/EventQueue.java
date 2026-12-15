import java.util.Arrays;

class Main {

    static String[] growQueue(String[] current, int newCapacity) {

        if (newCapacity < current.length) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        return Arrays.copyOf(current, newCapacity);
    }

    public static void main(String[] args) {

        String current[] = {"Event1", "Event2", "Event3"};

        String result[] = growQueue(current, 6);

        System.out.println(Arrays.toString(result));
    }
}