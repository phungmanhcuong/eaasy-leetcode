class Solution {
    public List<Integer> addToArrayForm(int[] num, int k) {
        LinkedList<Integer> res = new LinkedList<>();
        int carry = k; // everything not yet added, k included
        for (int i = num.length - 1; i >= 0 || carry > 0; i--) {
            if (i >= 0) {
                carry += num[i];
            }
            res.addFirst(carry % 10);
            carry /= 10;
        }
        return res;
    }
}
