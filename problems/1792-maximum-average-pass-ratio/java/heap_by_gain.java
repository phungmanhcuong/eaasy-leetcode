class Solution {
    public double maxAverageRatio(int[][] classes, int extraStudents) {
        PriorityQueue<double[]> heap = new PriorityQueue<>((a, b) -> Double.compare(b[0], a[0])); // biggest gain first
        for (int[] c : classes) {
            heap.add(new double[] {gain(c[0], c[1]), c[0], c[1]});
        }
        for (int s = 0; s < extraStudents; s++) {
            double[] top = heap.poll();
            int pass = (int) top[1] + 1; // one more student who passes
            int total = (int) top[2] + 1;
            heap.add(new double[] {gain(pass, total), pass, total});
        }
        double sum = 0;
        for (double[] c : heap) {
            sum += c[1] / c[2];
        }
        return sum / classes.length;
    }

    /** How much the ratio rises if one more passing student joins. */
    private double gain(int pass, int total) {
        return (double) (pass + 1) / (total + 1) - (double) pass / total;
    }
}
