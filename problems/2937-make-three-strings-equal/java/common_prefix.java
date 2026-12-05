class Solution {
    public int findMinimumOperations(String s1, String s2, String s3) {
        int common = 0;
        int shortest = Math.min(s1.length(), Math.min(s2.length(), s3.length()));
        while (common < shortest && s1.charAt(common) == s2.charAt(common)
                && s2.charAt(common) == s3.charAt(common)) {
            common++;
        }
        if (common == 0) {
            return -1; // the first letters differ, and they can never be deleted
        }
        return s1.length() + s2.length() + s3.length() - 3 * common; // delete everything after the prefix
    }
}
