class Solution {
    public String reverseParentheses(String s) {
        int n = s.length();
        int[] partner = new int[n];
        Deque<Integer> open = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '(') {
                open.push(i);
            } else if (s.charAt(i) == ')') {
                int j = open.pop();
                partner[i] = j;
                partner[j] = i;
            }
        }
        StringBuilder sb = new StringBuilder();
        int direction = 1;
        for (int i = 0; i < n; i += direction) {
            char c = s.charAt(i);
            if (c == '(' || c == ')') {
                i = partner[i]; // enter the group at its other end
                direction = -direction; // and read it the other way
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
