class Solution {
    public String longestDiverseString(int a, int b, int c) {
        int[] left = {a, b, c};
        StringBuilder sb = new StringBuilder();
        while (true) {
            Integer[] order = {0, 1, 2};
            Arrays.sort(order, (x, y) -> left[y] - left[x]); // most copies left first
            boolean wrote = false;
            for (int k : order) {
                if (left[k] == 0) {
                    break;
                }
                char ch = (char) ('a' + k);
                int n = sb.length();
                if (n >= 2 && sb.charAt(n - 1) == ch && sb.charAt(n - 2) == ch) {
                    continue; // a third one in a row is not allowed
                }
                sb.append(ch);
                left[k]--;
                wrote = true;
                break;
            }
            if (!wrote) {
                return sb.toString(); // no letter can be written any more
            }
        }
    }
}
