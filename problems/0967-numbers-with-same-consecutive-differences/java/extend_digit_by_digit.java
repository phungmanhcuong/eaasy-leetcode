class Solution {
    public int[] numsSameConsecDiff(int n, int k) {
        List<Integer> current = new ArrayList<>();
        for (int d = 1; d <= 9; d++) {
            current.add(d); // no leading zero
        }
        for (int length = 1; length < n; length++) {
            List<Integer> next = new ArrayList<>();
            for (int x : current) {
                int last = x % 10;
                if (last + k <= 9) {
                    next.add(x * 10 + last + k);
                }
                if (k != 0 && last - k >= 0) { // for k = 0 both choices are the same digit
                    next.add(x * 10 + last - k);
                }
            }
            current = next;
        }
        int[] res = new int[current.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = current.get(i);
        }
        return res;
    }
}
