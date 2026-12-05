class Solution {
    public int compareVersion(String version1, String version2) {
        int i = 0;
        int j = 0;
        int m = version1.length();
        int n = version2.length();
        while (i < m || j < n) {
            int x = 0;
            while (i < m && version1.charAt(i) != '.') {
                x = x * 10 + (version1.charAt(i++) - '0'); // read one revision number
            }
            int y = 0;
            while (j < n && version2.charAt(j) != '.') {
                y = y * 10 + (version2.charAt(j++) - '0');
            }
            if (x != y) {
                return x < y ? -1 : 1;
            }
            i++; // step over the dot (or past the end)
            j++;
        }
        return 0;
    }
}
