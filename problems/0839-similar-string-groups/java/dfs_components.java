class Solution {
    public int numSimilarGroups(String[] strs) {
        int n = strs.length;
        boolean[] seen = new boolean[n];
        int groups = 0;
        for (int start = 0; start < n; start++) {
            if (seen[start]) {
                continue;
            }
            groups++;
            Deque<Integer> stack = new ArrayDeque<>();
            stack.push(start);
            seen[start] = true;
            while (!stack.isEmpty()) {
                int i = stack.pop();
                for (int j = 0; j < n; j++) { // the neighbours are found by testing every other string
                    if (!seen[j] && similar(strs[i], strs[j])) {
                        seen[j] = true;
                        stack.push(j);
                    }
                }
            }
        }
        return groups;
    }

    private boolean similar(String a, String b) {
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i) && ++diff > 2) {
                return false;
            }
        }
        return true;
    }
}
