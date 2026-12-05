class Solution {
    public double[] sampleStats(int[] count) {
        long total = 0;
        double sum = 0;
        int min = -1;
        int max = -1;
        int mode = 0;
        for (int v = 0; v < count.length; v++) {
            if (count[v] == 0) {
                continue;
            }
            if (min < 0) {
                min = v;
            }
            max = v;
            total += count[v];
            sum += (double) v * count[v];
            if (count[v] > count[mode]) {
                mode = v;
            }
        }
        // the median is the average of the samples with ranks (total + 1) / 2 and (total + 2) / 2 (1-based)
        long rankA = (total + 1) / 2;
        long rankB = (total + 2) / 2;
        int valueA = -1;
        int valueB = -1;
        long seen = 0;
        for (int v = 0; v < count.length; v++) {
            seen += count[v];
            if (valueA < 0 && seen >= rankA) {
                valueA = v;
            }
            if (valueB < 0 && seen >= rankB) {
                valueB = v;
            }
        }
        return new double[] {min, max, sum / total, (valueA + valueB) / 2.0, mode};
    }
}
