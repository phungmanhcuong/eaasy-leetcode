class Solution {
    public String arrangeWords(String text) {
        String[] words = text.toLowerCase().split(" ");
        // Arrays.sort on objects is stable: words of equal length keep their original order
        Arrays.sort(words, (a, b) -> a.length() - b.length());
        String joined = String.join(" ", words);
        return Character.toUpperCase(joined.charAt(0)) + joined.substring(1);
    }
}
