class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int[] w = people.clone();
        Arrays.sort(w);
        int light = 0;
        int heavy = w.length - 1;
        int boats = 0;
        while (light <= heavy) {
            if (w[light] + w[heavy] <= limit) {
                light++; // the lightest person rides with the heaviest
            }
            heavy--; // the heaviest person leaves in this boat either way
            boats++;
        }
        return boats;
    }
}
