import java.util.HashMap;
import java.util.Map;

/**
 * O(1) Least Recently Used (LRU) Cache
 * Data Structures: HashMap + Doubly Linked List (with dummy head/tail)
 */
public class LRUCache {

    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map = new HashMap<>();
    private final Node head = new Node(-1, -1); // MRU sentinel
    private final Node tail = new Node(-1, -1); // LRU sentinel

    public LRUCache(int capacity) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be > 0");
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) return -1;
        remove(node);
        insertFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node existing = map.get(key);
            existing.value = value;
            remove(existing);
            insertFront(existing);
            return;
        }
        if (map.size() == capacity) {
            Node lru = tail.prev;
            remove(lru);
            map.remove(lru.key);
        }
        Node created = new Node(key, value);
        insertFront(created);
        map.put(key, created);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void insertFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 100);
        cache.put(2, 200);
        System.out.println("get(1)=" + cache.get(1)); // 100 (1 is now MRU)
        cache.put(3, 300);                              // evicts key 2
        System.out.println("get(2)=" + cache.get(2)); // -1
        System.out.println("get(3)=" + cache.get(3)); // 300
    }
}
