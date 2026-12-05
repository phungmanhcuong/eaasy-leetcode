class AllOne {
    private final Map<String, Integer> count = new HashMap<>();

    public AllOne() {
    }

    public void inc(String key) {
        count.merge(key, 1, Integer::sum);
    }

    public void dec(String key) {
        if (count.merge(key, -1, Integer::sum) == 0) {
            count.remove(key);
        }
    }

    public String getMaxKey() {
        String best = "";
        int top = 0;
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() > top) {
                top = e.getValue();
                best = e.getKey();
            }
        }
        return best;
    }

    public String getMinKey() {
        String best = "";
        int low = Integer.MAX_VALUE;
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() < low) {
                low = e.getValue();
                best = e.getKey();
            }
        }
        return best;
    }
}
