class Solution {
    public int[] decimalRepresentation(int n) {
        List<Integer> parts = new ArrayList<>();
        for (int place = 1; n > 0; place *= 10, n /= 10) {
            if (n % 10 != 0) {
                parts.add((n % 10) * place); // skip zero digits
            }
        }
        int[] res = new int[parts.size()];
        for (int i = 0; i < res.length; i++) {
            res[i] = parts.get(res.length - 1 - i); // largest place first
        }
        return res;
    }
}
