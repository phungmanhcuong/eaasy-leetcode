class Solution {
    public int[][] kClosest(int[][] points, int k) {
        int[][] sorted = points.clone();
        // squared distances preserve the order and stay in integers
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0] * a[0] + a[1] * a[1], b[0] * b[0] + b[1] * b[1]));
        return Arrays.copyOfRange(sorted, 0, k);
    }
}
