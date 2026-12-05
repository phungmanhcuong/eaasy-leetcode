class Solution {
    public int titleToNumber(String columnTitle) {
        long res = 0;
        long power = 1; // 26^k for the k-th letter from the right
        for (int i = columnTitle.length() - 1; i >= 0; i--) {
            res += (columnTitle.charAt(i) - 'A' + 1) * power;
            power *= 26; // long: the last unused power can pass the int range
        }
        return (int) res;
    }
}
