class Solution {
    private int[] tree; // Fenwick tree: how many digits at or before a position were already moved out

    public String minInteger(String num, int k) {
        int n = num.length();
        tree = new int[n + 1];
        Deque<Integer>[] where = new ArrayDeque[10]; // positions of each digit, left to right
        for (int d = 0; d < 10; d++) {
            where[d] = new ArrayDeque<>();
        }
        for (int i = 0; i < n; i++) {
            where[num.charAt(i) - '0'].add(i);
        }
        StringBuilder sb = new StringBuilder();
        for (int step = 0; step < n; step++) {
            for (int d = 0; d < 10; d++) { // the smallest digit that can reach the front
                if (where[d].isEmpty()) {
                    continue;
                }
                int pos = where[d].peek();
                int cost = pos - movedBefore(pos); // digits still in front of it
                if (cost <= k) {
                    k -= cost;
                    sb.append((char) ('0' + d));
                    where[d].poll();
                    markMoved(pos);
                    break;
                }
            }
        }
        return sb.toString();
    }

    private void markMoved(int pos) {
        for (int i = pos + 1; i < tree.length; i += i & -i) {
            tree[i]++;
        }
    }

    private int movedBefore(int pos) { // moved digits at positions 0 .. pos - 1
        int s = 0;
        for (int i = pos; i > 0; i -= i & -i) {
            s += tree[i];
        }
        return s;
    }
}
