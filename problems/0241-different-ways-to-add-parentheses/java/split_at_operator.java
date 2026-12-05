class Solution {
    private final Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> cached = memo.get(expression);
        if (cached != null) {
            return cached;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c != '+' && c != '-' && c != '*') {
                continue;
            }
            // take this operator as the LAST one applied: everything left of it and everything right of it
            for (int a : diffWaysToCompute(expression.substring(0, i))) {
                for (int b : diffWaysToCompute(expression.substring(i + 1))) {
                    res.add(c == '+' ? a + b : c == '-' ? a - b : a * b);
                }
            }
        }
        if (res.isEmpty()) {
            res.add(Integer.parseInt(expression)); // no operator: a plain number
        }
        memo.put(expression, res);
        return res;
    }
}
