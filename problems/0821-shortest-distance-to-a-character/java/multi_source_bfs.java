class Solution {
    public int[] shortestToChar(String s, char c) {
        int n = s.length();
        int[] res = new int[n];
        Arrays.fill(res, -1);
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == c) {
                res[i] = 0; // every occurrence is a source
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) {
            int i = queue.poll();
            for (int j = i - 1; j <= i + 1; j += 2) {
                if (j >= 0 && j < n && res[j] < 0) {
                    res[j] = res[i] + 1;
                    queue.add(j);
                }
            }
        }
        return res;
    }
}
