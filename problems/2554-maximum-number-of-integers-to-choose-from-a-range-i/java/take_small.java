class Solution {
    public int maxCount(int[] banned, int n, int maxSum) {
        Set<Integer> ban = new HashSet<>();
        for (int b : banned) {
            ban.add(b);
        }
        int count = 0;
        long sum = 0;
        for (int x = 1; x <= n; x++) {
            if (ban.contains(x)) {
                continue;
            }
            if (sum + x > maxSum) {
                break; // bigger numbers would not fit either
            }
            sum += x;
            count++;
        }
        return count;
    }
}
