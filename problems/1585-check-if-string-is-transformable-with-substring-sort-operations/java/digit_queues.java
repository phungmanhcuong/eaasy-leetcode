class Solution {
    public boolean isTransformable(String s, String t) {
        Deque<Integer>[] where = new ArrayDeque[10]; // unused positions of each digit in s, left to right
        for (int d = 0; d < 10; d++) {
            where[d] = new ArrayDeque<>();
        }
        for (int i = 0; i < s.length(); i++) {
            where[s.charAt(i) - '0'].add(i);
        }
        for (char ch : t.toCharArray()) {
            int d = ch - '0';
            if (where[d].isEmpty()) {
                return false; // s does not have this digit (any more)
            }
            int pos = where[d].peek();
            for (int smaller = 0; smaller < d; smaller++) {
                if (!where[smaller].isEmpty() && where[smaller].peek() < pos) {
                    return false; // a smaller digit is in front of it: sorting can never move d past it
                }
            }
            where[d].poll();
        }
        return true;
    }
}
