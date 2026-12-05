class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        int[] h = heaters.clone();
        Arrays.sort(h);
        int radius = 0;
        for (int house : houses) {
            int lo = 0;
            int hi = h.length; // first heater at or to the right of the house
            while (lo < hi) {
                int mid = (lo + hi) >>> 1;
                if (h[mid] < house) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            int right = lo < h.length ? h[lo] - house : Integer.MAX_VALUE;
            int left = lo > 0 ? house - h[lo - 1] : Integer.MAX_VALUE;
            radius = Math.max(radius, Math.min(left, right)); // the worst house decides
        }
        return radius;
    }
}
