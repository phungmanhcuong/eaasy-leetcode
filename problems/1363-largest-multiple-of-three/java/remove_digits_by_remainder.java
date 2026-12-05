class Solution {
    public String largestMultipleOfThree(int[] digits) {
        int[] count = new int[10];
        int sum = 0;
        for (int d : digits) {
            count[d]++;
            sum += d;
        }
        int r = sum % 3;
        if (r != 0) {
            // remove one digit with remainder r, or else two digits with remainder 3 - r; smallest first
            if (!removeSmallest(count, r, 1)) {
                removeSmallest(count, 3 - r, 2);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int d = 9; d >= 0; d--) {
            for (int k = 0; k < count[d]; k++) {
                sb.append(d); // biggest digits first
            }
        }
        if (sb.length() > 0 && sb.charAt(0) == '0') {
            return "0"; // only zeros are left
        }
        return sb.toString();
    }

    /** Remove `times` digits whose value mod 3 equals `rem`, smallest digits first; false if not enough. */
    private boolean removeSmallest(int[] count, int rem, int times) {
        int available = 0;
        for (int d = rem; d <= 9; d += 3) {
            available += count[d];
        }
        if (available < times) {
            return false;
        }
        for (int d = rem; d <= 9 && times > 0; d += 3) {
            while (count[d] > 0 && times > 0) {
                count[d]--;
                times--;
            }
        }
        return true;
    }
}
