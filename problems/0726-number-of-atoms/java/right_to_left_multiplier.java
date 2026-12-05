class Solution {
    public String countOfAtoms(String formula) {
        Map<String, Integer> counts = new TreeMap<>();
        Deque<Integer> mult = new ArrayDeque<>(); // product of the multipliers of the enclosing groups
        mult.push(1);
        int i = formula.length() - 1;
        while (i >= 0) {
            int end = i;
            while (Character.isDigit(formula.charAt(i))) {
                i--; // a number, if present, is read first when coming from the right
            }
            int num = i < end ? Integer.parseInt(formula.substring(i + 1, end + 1)) : 1;
            char c = formula.charAt(i);
            if (c == ')') {
                mult.push(mult.peek() * num); // everything inside is multiplied by num as well
                i--;
            } else if (c == '(') {
                mult.pop();
                i--;
            } else {
                int last = i;
                while (Character.isLowerCase(formula.charAt(i))) {
                    i--; // back to the upper-case letter that starts the name
                }
                counts.merge(formula.substring(i, last + 1), num * mult.peek(), Integer::sum);
                i--;
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            sb.append(e.getKey());
            if (e.getValue() > 1) {
                sb.append(e.getValue());
            }
        }
        return sb.toString();
    }
}
