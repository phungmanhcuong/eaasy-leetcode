class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int[][] types = boxTypes.clone();
        Arrays.sort(types, (a, b) -> b[1] - a[1]); // most units per box first
        int units = 0;
        for (int[] t : types) {
            int take = Math.min(truckSize, t[0]);
            units += take * t[1];
            truckSize -= take;
            if (truckSize == 0) {
                break;
            }
        }
        return units;
    }
}
