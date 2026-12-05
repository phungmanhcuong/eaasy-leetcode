class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder res = new StringBuilder();
        StringBuilder suffix = new StringBuilder("a"); // grows by one 'a' per word
        for (String word : sentence.split(" ")) {
            if (res.length() > 0) {
                res.append(' ');
            }
            if ("aeiouAEIOU".indexOf(word.charAt(0)) >= 0) {
                res.append(word);
            } else {
                res.append(word, 1, word.length()).append(word.charAt(0)); // the first letter moves to the end
            }
            res.append("ma").append(suffix);
            suffix.append('a');
        }
        return res.toString();
    }
}
