class Solution {
    public double[] calcEquation(List<List<String>> equations, double[] values, List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>(); // graph[a][b] = a / b
        for (int i = 0; i < values.length; i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            graph.computeIfAbsent(a, k -> new HashMap<>()).put(b, values[i]);
            graph.computeIfAbsent(b, k -> new HashMap<>()).put(a, 1.0 / values[i]);
        }
        double[] res = new double[queries.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = search(graph, queries.get(i).get(0), queries.get(i).get(1));
        }
        return res;
    }

    private double search(Map<String, Map<String, Double>> graph, String from, String to) {
        if (!graph.containsKey(from) || !graph.containsKey(to)) {
            return -1.0;
        }
        Map<String, Double> value = new HashMap<>(); // value[x] = from / x for every node reached
        value.put(from, 1.0);
        Deque<String> queue = new ArrayDeque<>();
        queue.add(from);
        while (!queue.isEmpty()) {
            String x = queue.poll();
            if (x.equals(to)) {
                return value.get(x);
            }
            for (Map.Entry<String, Double> e : graph.get(x).entrySet()) {
                if (!value.containsKey(e.getKey())) {
                    value.put(e.getKey(), value.get(x) * e.getValue()); // from / y = (from / x) * (x / y)
                    queue.add(e.getKey());
                }
            }
        }
        return -1.0;
    }
}
