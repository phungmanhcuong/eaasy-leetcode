class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        int minX = Integer.MAX_VALUE;
        int minY = Integer.MAX_VALUE;
        int maxX = Integer.MIN_VALUE;
        int maxY = Integer.MIN_VALUE;
        long area = 0;
        Set<Long> odd = new HashSet<>(); // corner points seen an odd number of times
        for (int[] r : rectangles) {
            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);
            area += (long) (r[2] - r[0]) * (r[3] - r[1]);
            for (long key : new long[] {key(r[0], r[1]), key(r[0], r[3]), key(r[2], r[1]), key(r[2], r[3])}) {
                if (!odd.add(key)) {
                    odd.remove(key); // seen an even number of times now: toggle it out
                }
            }
        }
        if (area != (long) (maxX - minX) * (maxY - minY)) {
            return false;
        }
        // exactly the four corners of the bounding box may be left over
        return odd.size() == 4 && odd.contains(key(minX, minY)) && odd.contains(key(minX, maxY))
                && odd.contains(key(maxX, minY)) && odd.contains(key(maxX, maxY));
    }

    private long key(int x, int y) {
        return (long) x * 200003L + y; // coordinates are within [-10^5, 10^5]: the pair is encoded uniquely
    }
}
