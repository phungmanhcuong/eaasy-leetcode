class Solution {
    public String firstPalindrome(String[] words) {
        for (String w : words) {
            if (new StringBuilder(w).reverse().toString().equals(w)) {
                return w;
            }
        }
        return "";
    }
}
