class Solution {
    public String reverseVowels(String s) {
        StringBuilder vowels = new StringBuilder();
        for (char c : s.toCharArray()) {
            if ("aeiouAEIOU".indexOf(c) >= 0) {
                vowels.append(c);
            }
        }
        StringBuilder res = new StringBuilder(s.length());
        int next = vowels.length() - 1; // the vowels are handed out from the last one backwards
        for (char c : s.toCharArray()) {
            res.append("aeiouAEIOU".indexOf(c) >= 0 ? vowels.charAt(next--) : c);
        }
        return res.toString();
    }
}
