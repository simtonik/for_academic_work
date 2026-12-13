public class StringHashTable {
    private static final int INITIAL_CAPACITY = 8;
    private static final double MAX_LOAD_FACTOR = 0.75;

    private Node[] buckets;
    private int size;

    private static class Node {
        String key;
        String value;
        Node next;

        Node(String key, String value, Node next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    public StringHashTable() {
        buckets = new Node[INITIAL_CAPACITY];
        size = 0;
    }

    public void put(String key, String value) {
        int index = bucketIndex(key, buckets.length);
        Node current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }

            current = current.next;
        }

        if ((size + 1.0) / buckets.length > MAX_LOAD_FACTOR) {
            resize();
            index = bucketIndex(key, buckets.length);
        }

        buckets[index] = new Node(key, value, buckets[index]);
        size++;
    }

    public String get(String key) {
        Node node = findNode(key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(String key) {
        return findNode(key) != null;
    }

    public boolean remove(String key) {
        int index = bucketIndex(key, buckets.length);

        Node current = buckets[index];
        Node previous = null;

        while (current != null) {
            if (current.key.equals(key)) {
                if (previous == null) {
                    buckets[index] = current.next;
                } else {
                    previous.next = current.next;
                }

                size--;
                return true;
            }

            previous = current;
            current = current.next;
        }

        return false;
    }

    public int size() {
        return size;
    }

    private Node findNode(String key) {
        int index = bucketIndex(key, buckets.length);
        Node current = buckets[index];

        while (current != null) {
            if (current.key.equals(key)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    private int bucketIndex(String key, int capacity) {
        return Math.floorMod(key.hashCode(), capacity);
    }

    private void resize() {
        Node[] oldBuckets = buckets;
        buckets = new Node[oldBuckets.length * 2];

        for (Node first : oldBuckets) {
            Node current = first;

            while (current != null) {
                Node next = current.next;
                int index = bucketIndex(current.key, buckets.length);

                current.next = buckets[index];
                buckets[index] = current;

                current = next;
            }
        }
    }
}
