class Solution {
    private final Map<String, List<Character>> tops = new HashMap<>(); // "AB" -> letters allowed on top of A, B
    private final Map<String, Boolean> memo = new HashMap<>();

    public boolean pyramidTransition(String bottom, List<String> allowed) {
        for (String a : allowed) {
            tops.computeIfAbsent(a.substring(0, 2), key -> new ArrayList<>()).add(a.charAt(2));
        }
        return solve(bottom);
    }

    /** Can a pyramid be completed on top of this row? */
    private boolean solve(String row) {
        if (row.length() == 1) {
            return true;
        }
        Boolean known = memo.get(row);
        if (known != null) {
            return known;
        }
        boolean res = build(row, 0, new StringBuilder());
        memo.put(row, res);
        return res;
    }

    /** Choose the block above row[i], row[i + 1]; when the next row is complete, solve it. */
    private boolean build(String row, int i, StringBuilder next) {
        if (i == row.length() - 1) {
            return solve(next.toString());
        }
        for (char c : tops.getOrDefault(row.substring(i, i + 2), Collections.emptyList())) {
            next.append(c);
            if (build(row, i + 1, next)) {
                return true;
            }
            next.deleteCharAt(next.length() - 1);
        }
        return false;
    }
}
