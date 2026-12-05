class Solution {
    public String reverseWords(String s) {
        String[] words = s.trim().split(" +"); // one or more spaces between words
        Collections.reverse(Arrays.asList(words)); // the list is a view: this reverses the array
        return String.join(" ", words);
    }
}
