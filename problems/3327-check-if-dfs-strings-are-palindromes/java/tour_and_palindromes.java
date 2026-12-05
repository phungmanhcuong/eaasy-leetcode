class Solution {
    public boolean[] findAnswer(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i); // added in increasing order
        }
        char[] order = new char[n]; // the root's dfsStr: children first, then the node
        int[] start = new int[n]; // where each subtree's piece begins
        int[] end = new int[n]; // and ends
        int pos = 0;
        int[] next = new int[n]; // next child to visit
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        start[0] = 0;
        while (!stack.isEmpty()) {
            int v = stack.peek();
            if (next[v] < children.get(v).size()) {
                int c = children.get(v).get(next[v]++);
                start[c] = pos;
                stack.push(c);
            } else {
                order[pos] = s.charAt(v); // the node comes after its children
                end[v] = pos++;
                stack.pop();
            }
        }
        int[] rad = manacher(order);
        boolean[] res = new boolean[n];
        for (int v = 0; v < n; v++) {
            int l = start[v];
            int r = end[v];
            res[v] = rad[l + r + 1] >= r - l + 1; // the piece [l, r] is a palindrome
        }
        return res;
    }

    /** rad[c] for t = "#s0#s1#...#": the largest k with t[c-k..c+k] a palindrome. */
    private int[] manacher(char[] s) {
        int m = 2 * s.length + 1;
        char[] t = new char[m];
        for (int i = 0; i < m; i++) {
            t[i] = i % 2 == 0 ? '#' : s[i / 2];
        }
        int[] rad = new int[m];
        for (int i = 0, l = 0, r = -1; i < m; i++) {
            int k = i > r ? 0 : Math.min(rad[l + r - i], r - i);
            while (i - k - 1 >= 0 && i + k + 1 < m && t[i - k - 1] == t[i + k + 1]) {
                k++;
            }
            rad[i] = k;
            if (i + k > r) {
                l = i - k;
                r = i + k;
            }
        }
        return rad;
    }
}
