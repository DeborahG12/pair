
import java.util.Objects;

public class Pair<K, V> {
    private final K key;
    private final V value;

    // Constructor with validation (Bonus 1)
    public Pair(K key, V value) {
        if (key == null) {
            throw new IllegalArgumentException("Key cannot be null!");
        }
        this.key = key;
        this.value = value;
    }

    // Static factory method (Bonus 3)
    public static <K, V> Pair<K, V> create(K key, V value) {
        return new Pair<>(key, value);
    }

    public K getKey() {
        return key;
    }

    public V getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.format("(Key: %s, Value: %s)", key, value);
    }

    // specific equals and hashCode (Bonus 2)
    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Pair<?, ?> pair = (Pair<?, ?>) o;
        return Objects.equals(key, pair.key) && Objects.equals(value, pair.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}
