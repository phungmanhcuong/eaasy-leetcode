class Adapter {
    /**
     * args: [operations, parameters]. Returns the result of every operation; a getRandom result is replaced by "ok"
     * when the value is in the collection. A last entry reports whether getRandom draws each value in proportion
     * to its number of copies in the final content.
     */
    static Object run(List<Object> args) {
        List<?> ops = (List<?>) args.get(0);
        List<?> params = (List<?>) args.get(1);
        RandomizedCollection col = null;
        Map<Integer, Integer> model = new HashMap<>(); // value -> number of copies
        int size = 0;
        List<Object> out = new ArrayList<>();
        for (int i = 0; i < ops.size(); i++) {
            List<?> p = (List<?>) params.get(i);
            switch ((String) ops.get(i)) {
                case "RandomizedCollection":
                    col = new RandomizedCollection();
                    out.add(null);
                    break;
                case "insert": {
                    int v = ((Number) p.get(0)).intValue();
                    out.add(col.insert(v));
                    model.merge(v, 1, Integer::sum);
                    size++;
                    break;
                }
                case "remove": {
                    int v = ((Number) p.get(0)).intValue();
                    out.add(col.remove(v));
                    if (model.containsKey(v)) {
                        size--;
                        if (model.merge(v, -1, Integer::sum) == 0) {
                            model.remove(v);
                        }
                    }
                    break;
                }
                default: {
                    int r = col.getRandom();
                    out.add(model.containsKey(r) ? "ok" : "getRandom returned " + r + ", which is not in the collection");
                }
            }
        }
        int per = 10000; // expected number of draws per copy
        Map<Integer, Integer> seen = new HashMap<>();
        for (int t = 0; t < per * size; t++) {
            seen.merge(col.getRandom(), 1, Integer::sum);
        }
        for (int v : seen.keySet()) {
            if (!model.containsKey(v)) {
                out.add("getRandom returned " + v + ", which is not in the collection");
                return out;
            }
        }
        for (Map.Entry<Integer, Integer> e : model.entrySet()) {
            int want = per * e.getValue();
            int c = seen.getOrDefault(e.getKey(), 0);
            if (c < want * 0.93 || c > want * 1.07) {
                out.add("not proportional: " + e.getKey() + " drawn " + c + " times, expected about " + want);
                return out;
            }
        }
        out.add("proportional");
        return out;
    }
}
