class Solution {
    private final Map<String, String> parent = new HashMap<>();
    private final Map<String, Double> ratio = new HashMap<>(); // ratio.get(x) = x / parent(x); after find: x / root

    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        for (int i = 0; i < values.length; i++) {
            union(equations.get(i).get(0), equations.get(i).get(1), values[i]);
        }
        double[] res = new double[queries.size()];
        for (int i = 0; i < res.length; i++) {
            String c = queries.get(i).get(0);
            String d = queries.get(i).get(1);
            if (!parent.containsKey(c) || !parent.containsKey(d) || !find(c).equals(find(d))) {
                res[i] = -1.0;
            } else {
                res[i] = ratio.get(c) / ratio.get(d); // (c / root) / (d / root)
            }
        }
        return res;
    }

    private String find(String x) {
        String p = parent.get(x);
        if (p.equals(x)) {
            return x;
        }
        String root = find(p); // after this call ratio.get(p) = p / root
        ratio.put(x, ratio.get(x) * ratio.get(p)); // x / root = (x / p) * (p / root)
        parent.put(x, root);
        return root;
    }

    /** Records a / b = value. */
    private void union(String a, String b, double value) {
        parent.putIfAbsent(a, a);
        ratio.putIfAbsent(a, 1.0);
        parent.putIfAbsent(b, b);
        ratio.putIfAbsent(b, 1.0);
        String ra = find(a);
        String rb = find(b);
        if (!ra.equals(rb)) {
            parent.put(ra, rb);
            // ra / rb = (a / b) * (b / rb) / (a / ra)
            ratio.put(ra, value * ratio.get(b) / ratio.get(a));
        }
    }
}
