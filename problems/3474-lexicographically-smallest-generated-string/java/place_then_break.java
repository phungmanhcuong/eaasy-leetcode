class Solution {
    public String generateString(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        char[] word = new char[n + m - 1];
        boolean[] fixed = new boolean[n + m - 1]; // set by a 'T' rule
        Arrays.fill(word, 'a');
        for (int i = 0; i < n; i++) {
            if (str1.charAt(i) == 'T') {
                for (int t = 0; t < m; t++) {
                    if (fixed[i + t] && word[i + t] != str2.charAt(t)) {
                        return ""; // two 'T' rules disagree
                    }
                    word[i + t] = str2.charAt(t);
                    fixed[i + t] = true;
                }
            }
        }
        for (int i = 0; i < n; i++) {
            if (str1.charAt(i) == 'F' && matches(word, str2, i)) {
                int j = i + m - 1;
                while (j >= i && fixed[j]) {
                    j--; // the last letter we are free to change
                }
                if (j < i) {
                    return ""; // every letter is forced by a 'T' rule
                }
                word[j] = 'b'; // the smallest change, as far right as possible
            }
        }
        return new String(word);
    }

    private boolean matches(char[] word, String str2, int i) {
        for (int t = 0; t < str2.length(); t++) {
            if (word[i + t] != str2.charAt(t)) {
                return false;
            }
        }
        return true;
    }
}
