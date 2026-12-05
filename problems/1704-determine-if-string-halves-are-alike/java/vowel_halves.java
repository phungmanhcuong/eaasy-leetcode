class Solution {
    public boolean halvesAreAlike(String s) {
        String vowels = "aeiouAEIOU";
        int half = s.length() / 2;
        int balance = 0; // vowels in the first half minus vowels in the second half
        for (int i = 0; i < s.length(); i++) {
            if (vowels.indexOf(s.charAt(i)) >= 0) {
                balance += i < half ? 1 : -1;
            }
        }
        return balance == 0;
    }
}
