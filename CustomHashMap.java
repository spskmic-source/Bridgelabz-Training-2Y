import java.util.LinkedList;

public class CustomHashMap<K, V> {

    private static class Entry<K, V> {
        final K key;
        V value;
        Entry(K key, V value) { this.key = key; this.value = value; }
    }

    private LinkedList<Entry<K, V>>[] buckets;
    private int size = 0;
    private static final double LOAD_FACTOR = 0.75;

    @SuppressWarnings("unchecked")
    public CustomHashMap() {
        buckets = new LinkedList[16];
    }

    private int indexFor(K key, int length) {
        return (key == null ? 0 : (key.hashCode() & 0x7fffffff)) % length;
    }

    public void put(K key, V value) {
        if (size >= buckets.length * LOAD_FACTOR) resize();
        int idx = indexFor(key, buckets.length);
        if (buckets[idx] == null) buckets[idx] = new LinkedList<>();

        for (Entry<K, V> e : buckets[idx]) {
            if (java.util.Objects.equals(e.key, key)) { e.value = value; return; } // update
        }
        buckets[idx].add(new Entry<>(key, value));
        size++;
    }

    public V get(K key) {
        int idx = indexFor(key, buckets.length);
        if (buckets[idx] == null) return null;
        for (Entry<K, V> e : buckets[idx]) {
            if (java.util.Objects.equals(e.key, key)) return e.value;
        }
        return null;
    }

    public boolean remove(K key) {
        int idx = indexFor(key, buckets.length);
        if (buckets[idx] == null) return false;
        boolean removed = buckets[idx].removeIf(e -> java.util.Objects.equals(e.key, key));
        if (removed) size--;
        return removed;
    }

    public boolean containsKey(K key) { return get(key) != null; }
    public int size() { return size; }

    @SuppressWarnings("unchecked")
    private void resize() {
        LinkedList<Entry<K, V>>[] old = buckets;
        buckets = new LinkedList[old.length * 2];
        for (LinkedList<Entry<K, V>> bucket : old) {
            if (bucket == null) continue;
            for (Entry<K, V> e : bucket) {
                int idx = indexFor(e.key, buckets.length);
                if (buckets[idx] == null) buckets[idx] = new LinkedList<>();
                buckets[idx].add(e);
            }
        }
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();
        map.put("apple", 1);
        map.put("banana", 2);
        map.put("cherry", 3);
        map.put("apple", 10); // update
        System.out.println(map.get("apple"));   
        System.out.println(map.get("banana"));  
        System.out.println(map.remove("banana")); 
        System.out.println(map.get("banana"));  
        System.out.println("Size: " + map.size()); 

        for (int i = 0; i < 100; i++) map.put("key" + i, i); 
        System.out.println(map.get("key57"));   
        System.out.println("Size: " + map.size()); 
    }
}