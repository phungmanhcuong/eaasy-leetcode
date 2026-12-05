class Solution {
    public int kSimilarity(String s1, String s2) {
        if (s1.equals(s2)) {
            return 0;
        }
        Set<String> seen = new HashSet<>();
        Deque<String> queue = new ArrayDeque<>();
        queue.add(s1);
        seen.add(s1);
        for (int swaps = 1; !queue.isEmpty(); swaps++) {
            for (int size = queue.size(); size > 0; size--) {
                char[] cur = queue.poll().toCharArray();
                int i = 0;
                while (cur[i] == s2.charAt(i)) {
                    i++; // the first position that is still wrong
                }
                for (int j = i + 1; j < cur.length; j++) {
                    // bring the needed letter to position i; never disturb a position that is already right
                    if (cur[j] == s2.charAt(i) && cur[j] != s2.charAt(j)) {
                        swap(cur, i, j);
                        String next = new String(cur);
                        if (next.equals(s2)) {
                            return swaps;
                        }
                        if (seen.add(next)) {
                            queue.add(next);
                        }
                        swap(cur, i, j);
                    }
                }
            }
        }
        return -1;
    }

    private void swap(char[] a, int i, int j) {
        char t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
