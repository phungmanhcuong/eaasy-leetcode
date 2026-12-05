class Solution {
    public long numberOfWeeks(int[] milestones) {
        long total = 0;
        long biggest = 0;
        for (int m : milestones) {
            total += m;
            biggest = Math.max(biggest, m);
        }
        long rest = total - biggest;
        // the biggest project needs another project between each of its weeks
        return biggest <= rest + 1 ? total : 2 * rest + 1;
    }
}
