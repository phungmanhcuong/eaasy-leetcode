class Solution {
    public int titleToNumber(String columnTitle) {
        int res = 0;
        for (char c : columnTitle.toCharArray()) {
            res = res * 26 + (c - 'A' + 1); // shift what was read one place up, then add this letter (A = 1)
        }
        return res;
    }
}
