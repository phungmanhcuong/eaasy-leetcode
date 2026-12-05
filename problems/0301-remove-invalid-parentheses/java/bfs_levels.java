class Solution {
    public List<String> removeInvalidParentheses(String s) {
        Set<String> level = new HashSet<>();
        level.add(s);
        while (true) {
            List<String> valid = new ArrayList<>();
            for (String t : level) {
                if (isValid(t)) {
                    valid.add(t);
                }
            }
            if (!valid.isEmpty()) {
                return valid; // the first level with valid strings uses the fewest removals
            }
            Set<String> next = new HashSet<>(); // every string with one more bracket removed
            for (String t : level) {
                for (int i = 0; i < t.length(); i++) {
                    char c = t.charAt(i);
                    if (c == '(' || c == ')') {
                        next.add(t.substring(0, i) + t.substring(i + 1));
                    }
                }
            }
            level = next;
        }
    }

    private boolean isValid(String t) {
        int depth = 0;
        for (char c : t.toCharArray()) {
            if (c == '(') {
                depth++;
            } else if (c == ')' && --depth < 0) {
                return false;
            }
        }
        return depth == 0;
    }
}
