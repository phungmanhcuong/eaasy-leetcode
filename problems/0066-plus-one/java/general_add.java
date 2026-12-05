class Solution {
    public int[] plusOne(int[] digits) {
        return add(digits, 1);
    }

    /** Adds a non-negative integer k to a number given as a digit array (problem 989). */
    private int[] add(int[] digits, int k) {
        LinkedList<Integer> res = new LinkedList<>();
        int carry = k; // the whole k travels as the carry
        for (int i = digits.length - 1; i >= 0 || carry > 0; i--) {
            if (i >= 0) {
                carry += digits[i];
            }
            res.addFirst(carry % 10);
            carry /= 10;
        }
        int[] out = new int[res.size()];
        int idx = 0;
        for (int d : res) {
            out[idx++] = d;
        }
        return out;
    }
}
