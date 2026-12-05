class Solution {
    public int[][] sortTheStudents(int[][] score, int k) {
        int[][] rows = score.clone();
        Arrays.sort(rows, (a, b) -> b[k] - a[k]); // highest score in exam k first
        return rows;
    }
}
