class Solution {
    public int romanToInt(String s) {
        int total = 0;
        int largest = 0; // the largest symbol value seen so far, coming from the right
        for (int i = s.length() - 1; i >= 0; i--) {
            int cur = "IVXLCDM".indexOf(s.charAt(i));
            int val = new int[] {1, 5, 10, 50, 100, 500, 1000}[cur];
            if (val < largest) {
                total -= val;
            } else {
                total += val;
                largest = val;
            }
        }
        return total;
    }
}
