package labs;
import java.util.*;
public class MemoryRepository<K, V> implements Repository<K, V> {
    private final Map<K, V> items = new HashMap<>();
    @Override
    public void put(K key, V value) { items.put(Objects.requireNonNull(key), Objects.requireNonNull(value)); }
    @Override
    public Optional<V> get(K key) { return Optional.ofNullable(items.get(key)); }
    @Override
    public boolean remove(K key) { return items.remove(key) != null; }
    @Override
    public int size() { return items.size(); }
}