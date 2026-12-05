class Solution {
    public String countOfAtoms(String formula) {
        Deque<Map<String, Integer>> stack = new ArrayDeque<>();
        stack.push(new TreeMap<>()); // the counts of the group currently open
        int i = 0;
        int n = formula.length();
        while (i < n) {
            char c = formula.charAt(i);
            if (c == '(') {
                stack.push(new TreeMap<>());
                i++;
            } else if (c == ')') {
                i++;
                int start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int mult = i > start ? Integer.parseInt(formula.substring(start, i)) : 1;
                Map<String, Integer> group = stack.pop();
                Map<String, Integer> outer = stack.peek();
                for (Map.Entry<String, Integer> e : group.entrySet()) {
                    outer.merge(e.getKey(), e.getValue() * mult, Integer::sum);
                }
            } else {
                int start = i++;
                while (i < n && Character.isLowerCase(formula.charAt(i))) {
                    i++; // an element: one upper-case letter, then lower-case letters
                }
                String name = formula.substring(start, i);
                start = i;
                while (i < n && Character.isDigit(formula.charAt(i))) {
                    i++;
                }
                int count = i > start ? Integer.parseInt(formula.substring(start, i)) : 1;
                stack.peek().merge(name, count, Integer::sum);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : stack.peek().entrySet()) { // TreeMap: names in sorted order
            sb.append(e.getKey());
            if (e.getValue() > 1) {
                sb.append(e.getValue());
            }
        }
        return sb.toString();
    }
}
