class Solution {
    public String smallestBeautifulString(String s, int k) {
        char[] a = s.toCharArray();
        int n = a.length;
        char top = (char) ('a' + k - 1);
        for (int i = n - 1; i >= 0; i--) {
            for (char c = (char) (a[i] + 1); c <= top; c++) { // the smallest letter that raises position i
                if (fits(a, i, c)) {
                    a[i] = c;
                    for (int j = i + 1; j < n; j++) { // then the smallest valid letters after it
                        for (char d = 'a'; d <= top; d++) {
                            if (fits(a, j, d)) {
                                a[j] = d;
                                break;
                            }
                        }
                    }
                    return new String(a);
                }
            }
        }
        return "";
    }

    /** No palindrome of length 2 or 3: c must differ from the two letters before it. */
    private boolean fits(char[] a, int i, char c) {
        return (i < 1 || a[i - 1] != c) && (i < 2 || a[i - 2] != c);
    }
}
