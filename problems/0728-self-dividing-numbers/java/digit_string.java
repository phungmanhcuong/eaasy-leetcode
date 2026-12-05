class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res = new ArrayList<>();
        for (int x = left; x <= right; x++) {
            boolean ok = true;
            for (char c : Integer.toString(x).toCharArray()) {
                if (c == '0' || x % (c - '0') != 0) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                res.add(x);
            }
        }
        return res;
    }
}
