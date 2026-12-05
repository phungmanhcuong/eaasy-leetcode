class Solution {
    public boolean reorderedPowerOf2(int n) {
        String signature = sortedDigits(n);
        for (int p = 1; p > 0 && p <= 1_000_000_000; p <<= 1) { // the 30 powers of two up to 10^9
            if (sortedDigits(p).equals(signature)) {
                return true;
            }
        }
        return false;
    }

    private String sortedDigits(int x) {
        char[] digits = Integer.toString(x).toCharArray();
        Arrays.sort(digits);
        return new String(digits);
    }
}
