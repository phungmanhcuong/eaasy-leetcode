class Solution {
    public int alternateDigitSum(int n) {
        String s = String.valueOf(n);
        int sum = 0;
        for (int i = 0; i < s.length(); i++) {
            int d = s.charAt(i) - '0';
            sum += i % 2 == 0 ? d : -d; // the first digit is positive
        }
        return sum;
    }
}
