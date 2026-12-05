class Solution {
    public int totalWaviness(int num1, int num2) {
        int total = 0;
        for (int x = num1; x <= num2; x++) {
            String s = Integer.toString(x);
            for (int i = 1; i + 1 < s.length(); i++) {
                char a = s.charAt(i - 1);
                char b = s.charAt(i);
                char c = s.charAt(i + 1);
                if ((b > a && b > c) || (b < a && b < c)) { // a peak or a valley
                    total++;
                }
            }
        }
        return total;
    }
}
