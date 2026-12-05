class Solution {
    public String reverseWords(String s) {
        String[] words = s.split(" ");
        int target = vowels(words[0]);
        for (int i = 1; i < words.length; i++) {
            if (vowels(words[i]) == target) {
                words[i] = new StringBuilder(words[i]).reverse().toString();
            }
        }
        return String.join(" ", words);
    }

    private int vowels(String w) {
        int c = 0;
        for (char ch : w.toCharArray()) {
            if ("aeiou".indexOf(ch) >= 0) {
                c++;
            }
        }
        return c;
    }
}
