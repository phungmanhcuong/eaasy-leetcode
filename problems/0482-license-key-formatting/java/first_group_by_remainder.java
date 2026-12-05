class Solution {
    public String licenseKeyFormatting(String s, int k) {
        String clean = s.replace("-", "").toUpperCase();
        int n = clean.length();
        if (n == 0) {
            return "";
        }
        int first = n % k == 0 ? k : n % k; // length of the first group
        StringBuilder sb = new StringBuilder(clean.substring(0, first));
        for (int i = first; i < n; i += k) {
            sb.append('-').append(clean, i, i + k);
        }
        return sb.toString();
    }
}
