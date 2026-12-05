class Solution {
    public int minSelection(int[][] availableIntervals, int[][] targetIntervals) {
        int[][] targets = targetIntervals.clone();
        Arrays.sort(targets, (x, y) -> Integer.compare(x[0], y[0]));
        List<int[]> parts = new ArrayList<>(); // targets merged when they overlap or touch
        for (int[] t : targets) {
            if (!parts.isEmpty() && t[0] <= parts.get(parts.size() - 1)[1]) {
                int[] last = parts.get(parts.size() - 1);
                last[1] = Math.max(last[1], t[1]);
            } else {
                parts.add(new int[] {t[0], t[1]});
            }
        }
        int[][] avail = availableIntervals.clone();
        Arrays.sort(avail, (x, y) -> Integer.compare(x[0], y[0]));
        int p = 0;
        long reach = Long.MIN_VALUE; // the furthest end among intervals starting early enough
        long covered = Long.MIN_VALUE; // everything up to here is covered
        int count = 0;
        for (int[] part : parts) {
            long a = part[0];
            long b = part[1];
            while (covered < b) {
                boolean fresh = covered < a; // the first uncovered point is a itself
                long limit = fresh ? a : covered;
                while (p < avail.length && avail[p][0] <= limit) {
                    reach = Math.max(reach, avail[p][1]);
                    p++;
                }
                if (fresh ? reach < a : reach <= covered) {
                    return -1; // nothing covers the next point
                }
                count++;
                covered = reach;
            }
        }
        return count;
    }
}
