class Solution {
    public int[] addNegabinary(int[] arr1, int[] arr2) {
        List<Integer> digits = new ArrayList<>(); // least significant first
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        int carry = 0;
        while (i >= 0 || j >= 0 || carry != 0) {
            int sum = carry;
            if (i >= 0) {
                sum += arr1[i--];
            }
            if (j >= 0) {
                sum += arr2[j--];
            }
            digits.add(sum & 1); // the digit is the parity (works for -1 as well)
            carry = -(sum >> 1); // two units here are worth minus one unit of the next position
        }
        while (digits.size() > 1 && digits.get(digits.size() - 1) == 0) {
            digits.remove(digits.size() - 1); // no leading zeros
        }
        int[] res = new int[digits.size()];
        for (int k = 0; k < res.length; k++) {
            res[k] = digits.get(res.length - 1 - k);
        }
        return res;
    }
}
