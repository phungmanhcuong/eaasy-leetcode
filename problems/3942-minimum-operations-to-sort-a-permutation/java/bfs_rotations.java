class Solution {
    public int minOperations(int[] nums) {
        int n = nums.length;
        int pos0 = 0;
        for (int i = 0; i < n; i++) {
            if (nums[i] == 0) {
                pos0 = i;
            }
        }
        boolean fwdOk = true; // reading forward from 0 gives 0, 1, 2, ...
        boolean backOk = true; // reading backward from 0 gives 0, 1, 2, ...
        for (int i = 0; i < n; i++) {
            fwdOk &= nums[(pos0 + i) % n] == i;
            backOk &= nums[((pos0 - i) % n + n) % n] == i;
        }
        // state: current array[i] = nums[(dir * i + off) mod n]; dir 0 means +1, dir 1 means -1
        int[][] dist = new int[2][n];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Deque<int[]> queue = new ArrayDeque<>();
        dist[0][0] = 0;
        queue.add(new int[] {0, 0});
        while (!queue.isEmpty()) {
            int[] s = queue.poll();
            int dir = s[0] == 0 ? 1 : -1;
            int off = s[1];
            if (off == pos0 && (dir == 1 ? fwdOk : backOk)) {
                return dist[s[0]][off]; // the array now reads 0, 1, ..., n - 1
            }
            int[][] next = {
                {s[0], ((off + dir) % n + n) % n}, // rotate left by one
                {1 - s[0], ((off + dir * (n - 1)) % n + n) % n} // reverse
            };
            for (int[] t : next) {
                if (dist[t[0]][t[1]] == -1) {
                    dist[t[0]][t[1]] = dist[s[0]][off] + 1;
                    queue.add(t);
                }
            }
        }
        return -1;
    }
}
