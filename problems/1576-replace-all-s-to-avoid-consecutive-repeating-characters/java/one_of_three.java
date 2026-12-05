class Solution {
    public String modifyString(String s) {
        char[] a = s.toCharArray();
        for (int i = 0; i < a.length; i++) {
            if (a[i] != '?') {
                continue;
            }
            for (char c = 'a'; c <= 'c'; c++) { // two neighbours can block at most two of these
                boolean leftOk = i == 0 || a[i - 1] != c;
                boolean rightOk = i == a.length - 1 || a[i + 1] != c;
                if (leftOk && rightOk) {
                    a[i] = c;
                    break;
                }
            }
        }
        return new String(a);
    }
}
