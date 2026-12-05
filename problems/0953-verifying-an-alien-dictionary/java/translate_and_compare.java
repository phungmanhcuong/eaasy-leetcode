class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        char[] toEnglish = new char[26];
        for (int i = 0; i < 26; i++) {
            toEnglish[order.charAt(i) - 'a'] = (char) ('a' + i); // the i-th alien letter becomes the i-th letter
        }
        String previous = "";
        for (String word : words) {
            StringBuilder sb = new StringBuilder();
            for (char c : word.toCharArray()) {
                sb.append(toEnglish[c - 'a']);
            }
            String translated = sb.toString();
            if (previous.compareTo(translated) > 0) {
                return false;
            }
            previous = translated;
        }
        return true;
    }
}
