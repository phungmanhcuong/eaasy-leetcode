class Solution {
    public int[] longestObstacleCourseAtEachPosition(int[] obstacles) {
        int n = obstacles.length;
        int[] tails = new int[n]; // tails[len - 1]: smallest last obstacle of a course of length len
        int size = 0;
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            int x = obstacles[i];
            int lo = 0;
            int hi = size;
            while (lo < hi) { // the first tail bigger than x (equal heights may repeat)
                int mid = (lo + hi) / 2;
                if (tails[mid] <= x) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            tails[lo] = x;
            if (lo == size) {
                size++;
            }
            res[i] = lo + 1; // the course ending with this obstacle
        }
        return res;
    }
}
