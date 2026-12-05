class Solution {
    public int[] findSubtreeSizes(int[] parent, String s) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int i = 1; i < n; i++) {
            children.get(parent[i]).add(i);
        }
        int[] newParent = parent.clone();
        Deque<Integer>[] lastWith = new ArrayDeque[26]; // closest ancestor with each letter
        for (int c = 0; c < 26; c++) {
            lastWith[c] = new ArrayDeque<>();
        }
        int[] preorder = new int[n];
        int len = 0;
        int[] next = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        lastWith[s.charAt(0) - 'a'].push(0);
        preorder[len++] = 0;
        while (!stack.isEmpty()) {
            int v = stack.peek();
            if (next[v] < children.get(v).size()) {
                int u = children.get(v).get(next[v]++);
                int c = s.charAt(u) - 'a';
                if (!lastWith[c].isEmpty()) {
                    newParent[u] = lastWith[c].peek(); // the closest ancestor with the same letter
                }
                lastWith[c].push(u);
                preorder[len++] = u;
                stack.push(u);
            } else {
                stack.pop();
                lastWith[s.charAt(v) - 'a'].pop(); // leaving v's subtree
            }
        }
        int[] size = new int[n];
        for (int i = n - 1; i >= 0; i--) { // children before parents (new parents are ancestors)
            int v = preorder[i];
            size[v] += 1;
            if (newParent[v] >= 0) {
                size[newParent[v]] += size[v];
            }
        }
        return size;
    }
}
