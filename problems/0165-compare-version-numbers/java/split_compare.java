class Solution {
    public int compareVersion(String version1, String version2) {
        String[] a = version1.split("\\."); // the dot is a regex metacharacter: escape it
        String[] b = version2.split("\\.");
        for (int i = 0; i < Math.max(a.length, b.length); i++) {
            int x = i < a.length ? Integer.parseInt(a[i]) : 0; // parseInt ignores leading zeros
            int y = i < b.length ? Integer.parseInt(b[i]) : 0;
            if (x != y) {
                return x < y ? -1 : 1;
            }
        }
        return 0;
    }
}
