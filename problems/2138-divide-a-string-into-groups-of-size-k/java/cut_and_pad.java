class Solution {
    public String[] divideString(String s, int k, char fill) {
        int groups = (s.length() + k - 1) / k;
        String[] res = new String[groups];
        for (int g = 0; g < groups; g++) {
            StringBuilder sb = new StringBuilder(s.substring(g * k, Math.min(s.length(), (g + 1) * k)));
            while (sb.length() < k) {
                sb.append(fill); // only the last piece can be short
            }
            res[g] = sb.toString();
        }
        return res;
    }
}
