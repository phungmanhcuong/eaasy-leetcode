class Solution {
    public int maximumGroups(int[] grades) {
        int n = grades.length;
        int k = 0;
        while ((long) (k + 1) * (k + 2) / 2 <= n) { // groups of sizes 1..k+1 still fit
            k++;
        }
        return k;
    }
}
