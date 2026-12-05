class Solution {
    public double[] getCollisionTimes(int[][] cars) {
        int n = cars.length;
        double[] res = new double[n];
        Deque<Integer> ahead = new ArrayDeque<>(); // cars in front that we might still hit, nearest on top
        for (int i = n - 1; i >= 0; i--) {
            res[i] = -1;
            while (!ahead.isEmpty()) {
                int j = ahead.peek();
                if (cars[i][1] <= cars[j][1]) {
                    ahead.pop(); // not faster than j: we only reach j after j slows down, i.e. after j merges
                    continue;
                }
                double t = (double) (cars[j][0] - cars[i][0]) / (cars[i][1] - cars[j][1]);
                if (res[j] > 0 && t > res[j]) {
                    ahead.pop(); // j merges into the car ahead of it before we arrive
                    continue;
                }
                res[i] = t; // we hit j while j still drives at its own speed
                break;
            }
            ahead.push(i);
        }
        return res;
    }
}
