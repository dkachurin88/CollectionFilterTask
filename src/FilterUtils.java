interface Filter<T> {
    T apply(T o);
}

public class FilterUtils {
    public static <T> T[] filter(T[] array, Filter<T> filter) {
        T[] result = java.util.Arrays.copyOf(array, array.length);
        for (int i = 0; i < array.length; i++) {
            result[i] = filter.apply(array[i]);
        }
        return result;
    }
}