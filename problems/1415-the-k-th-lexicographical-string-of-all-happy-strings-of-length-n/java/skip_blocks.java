class Solution {
    public String getHappyString(int n, int k) {
        int block = 1 << (n - 1); // strings that share the same first letter
        if (k > 3 * block) {
            return "";
        }
        k--; // count from 0
        StringBuilder sb = new StringBuilder();
        sb.append((char) ('a' + k / block));
        k %= block;
        for (int i = 1; i < n; i++) {
            block >>= 1; // strings that share the letters chosen so far plus one more
            char last = sb.charAt(sb.length() - 1);
            char[] options = new char[2];
            int t = 0;
            for (char c = 'a'; c <= 'c'; c++) {
                if (c != last) {
                    options[t++] = c; // the two letters allowed after `last`, in order
                }
            }
            sb.append(options[k / block]);
            k %= block;
        }
        return sb.toString();
    }
}
