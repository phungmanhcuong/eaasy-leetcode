class Adapter {
    /**
     * args: [operations, parameters]. Returns the result of every operation; a getRandom result is replaced by "ok"
     * when the value is in the set. A last entry reports whether getRandom is uniform over the final content.
     */
    static Object run(List<Object> args) {
        List<?> ops = (List<?>) args.get(0);
        List<?> params = (List<?>) args.get(1);
        RandomizedSet set = null;
        Set<Integer> model = new HashSet<>();
        List<Object> out = new ArrayList<>();
        for (int i = 0; i < ops.size(); i++) {
            List<?> p = (List<?>) params.get(i);
            switch ((String) ops.get(i)) {
                case "RandomizedSet":
                    set = new RandomizedSet();
                    out.add(null);
                    break;
                case "insert": {
                    int v = ((Number) p.get(0)).intValue();
                    out.add(set.insert(v));
                    model.add(v);
                    break;
                }
                case "remove": {
                    int v = ((Number) p.get(0)).intValue();
                    out.add(set.remove(v));
                    model.remove(v);
                    break;
                }
                default: {
                    int r = set.getRandom();
                    out.add(model.contains(r) ? "ok" : "getRandom returned " + r + ", which is not in the set");
                }
            }
        }
        int per = 10000; // expected number of times each value is drawn
        Map<Integer, Integer> seen = new HashMap<>();
        for (int t = 0; t < per * model.size(); t++) {
            seen.merge(set.getRandom(), 1, Integer::sum);
        }
        for (int v : seen.keySet()) {
            if (!model.contains(v)) {
                out.add("getRandom returned " + v + ", which is not in the set");
                return out;
            }
        }
        for (int v : model) {
            int c = seen.getOrDefault(v, 0);
            if (c < per * 0.93 || c > per * 1.07) {
                out.add("not uniform: " + v + " drawn " + c + " times, expected about " + per);
                return out;
            }
        }
        out.add("uniform");
        return out;
    }
}
