class Solution {
    public String removeTrailingZeros(String num) {
        int end = num.length();
        while (num.charAt(end - 1) == '0') {
            end--; // the number has no leading zeros, so it never becomes empty
        }
        return num.substring(0, end);
    }
}
