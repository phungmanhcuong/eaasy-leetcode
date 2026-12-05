class AllOne {
    /** All keys that currently have the same count. */
    private static class Bucket {
        final int count;
        final Set<String> keys = new LinkedHashSet<>();
        Bucket prev;
        Bucket next;

        Bucket(int count) {
            this.count = count;
        }
    }

    private final Bucket head = new Bucket(0); // sentinel before the smallest count
    private final Bucket tail = new Bucket(0); // sentinel after the largest count
    private final Map<String, Bucket> bucketOf = new HashMap<>();

    public AllOne() {
        head.next = tail;
        tail.prev = head;
    }

    public void inc(String key) {
        Bucket cur = bucketOf.get(key);
        Bucket from = cur == null ? head : cur; // a new key behaves like one with count 0
        Bucket to = from.next;
        if (to == tail || to.count != from.count + 1) {
            to = insertAfter(from, from.count + 1);
        }
        to.keys.add(key);
        bucketOf.put(key, to);
        if (cur != null) {
            removeKey(cur, key);
        }
    }

    public void dec(String key) {
        Bucket cur = bucketOf.get(key);
        if (cur.count == 1) {
            bucketOf.remove(key); // the count drops to 0: the key disappears
        } else {
            Bucket to = cur.prev;
            if (to == head || to.count != cur.count - 1) {
                to = insertAfter(cur.prev, cur.count - 1);
            }
            to.keys.add(key);
            bucketOf.put(key, to);
        }
        removeKey(cur, key);
    }

    public String getMaxKey() {
        return tail.prev == head ? "" : tail.prev.keys.iterator().next();
    }

    public String getMinKey() {
        return head.next == tail ? "" : head.next.keys.iterator().next();
    }

    private Bucket insertAfter(Bucket node, int count) {
        Bucket b = new Bucket(count);
        b.prev = node;
        b.next = node.next;
        node.next.prev = b;
        node.next = b;
        return b;
    }

    private void removeKey(Bucket b, String key) {
        b.keys.remove(key);
        if (b.keys.isEmpty()) { // an empty bucket leaves the list, so the ends are always real extremes
            b.prev.next = b.next;
            b.next.prev = b.prev;
        }
    }
}
