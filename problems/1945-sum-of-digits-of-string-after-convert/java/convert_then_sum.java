class Solution {
    public int getLucky(String s, int k) {
        int total = 0;
        for (char c : s.toCharArray()) {
            int v = c - 'a' + 1; // 1..26: add its digits (the first transform)
            total += v / 10 + v % 10;
        }
        for (int i = 1; i < k; i++) {
            int next = 0;
            while (total > 0) {
                next += total % 10;
                total /= 10;
            }
            total = next;
        }
        return total;
    }
}
