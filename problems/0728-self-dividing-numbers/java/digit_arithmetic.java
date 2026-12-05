class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> res = new ArrayList<>();
        for (int x = left; x <= right; x++) {
            if (selfDividing(x)) {
                res.add(x);
            }
        }
        return res;
    }

    private boolean selfDividing(int x) {
        for (int rest = x; rest > 0; rest /= 10) {
            int digit = rest % 10;
            if (digit == 0 || x % digit != 0) { // test for zero first: it must not be used as a divisor
                return false;
            }
        }
        return true;
    }
}
