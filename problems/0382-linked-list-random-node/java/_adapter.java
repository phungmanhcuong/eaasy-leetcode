class Adapter {
    /** args: [list values]. Draws many times and returns "uniform" when every node is drawn equally often. */
    static Object run(List<Object> args) {
        List<?> vals = (List<?>) args.get(0);
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        Map<Integer, Integer> copies = new HashMap<>();
        for (Object o : vals) {
            int v = ((Number) o).intValue();
            tail.next = new ListNode(v);
            tail = tail.next;
            copies.merge(v, 1, Integer::sum);
        }
        Solution sol = new Solution(dummy.next);
        int per = 10000; // expected number of draws per node
        Map<Integer, Integer> seen = new HashMap<>();
        for (int t = 0; t < per * vals.size(); t++) {
            seen.merge(sol.getRandom(), 1, Integer::sum);
        }
        for (int v : seen.keySet()) {
            if (!copies.containsKey(v)) {
                return "getRandom returned " + v + ", which is not in the list";
            }
        }
        for (Map.Entry<Integer, Integer> e : copies.entrySet()) {
            int want = per * e.getValue();
            int c = seen.getOrDefault(e.getKey(), 0);
            if (c < want * 0.93 || c > want * 1.07) {
                return "not uniform: " + e.getKey() + " drawn " + c + " times, expected about " + want;
            }
        }
        return "uniform";
    }
}
