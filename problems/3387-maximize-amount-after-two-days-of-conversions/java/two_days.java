class Solution {
    public double maxAmount(String initialCurrency, List<List<String>> pairs1, double[] rates1,
                            List<List<String>> pairs2, double[] rates2) {
        Map<String, Double> day1 = rates(initialCurrency, pairs1, rates1); // 1 unit -> how much of each currency
        Map<String, Double> day2 = rates(initialCurrency, pairs2, rates2);
        double best = 1.0; // doing nothing
        for (Map.Entry<String, Double> e : day1.entrySet()) {
            Double back = day2.get(e.getKey());
            if (back != null) {
                best = Math.max(best, e.getValue() / back); // go to c on day 1, back on day 2
            }
        }
        return best;
    }

    /** How much of each reachable currency one unit of the start buys. */
    private Map<String, Double> rates(String start, List<List<String>> pairs, double[] rate) {
        Map<String, List<Object[]>> adj = new HashMap<>();
        for (int i = 0; i < pairs.size(); i++) {
            String a = pairs.get(i).get(0);
            String b = pairs.get(i).get(1);
            adj.computeIfAbsent(a, z -> new ArrayList<>()).add(new Object[] {b, rate[i]});
            adj.computeIfAbsent(b, z -> new ArrayList<>()).add(new Object[] {a, 1.0 / rate[i]}); // the reverse trade
        }
        Map<String, Double> amount = new HashMap<>();
        amount.put(start, 1.0);
        Deque<String> stack = new ArrayDeque<>();
        stack.push(start);
        while (!stack.isEmpty()) {
            String v = stack.pop();
            for (Object[] e : adj.getOrDefault(v, List.of())) {
                String u = (String) e[0];
                if (!amount.containsKey(u)) {
                    amount.put(u, amount.get(v) * (double) e[1]);
                    stack.push(u);
                }
            }
        }
        return amount;
    }
}
