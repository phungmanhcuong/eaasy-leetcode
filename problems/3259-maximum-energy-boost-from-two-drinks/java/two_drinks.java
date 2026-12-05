class Solution {
    public long maxEnergyBoost(int[] energyDrinkA, int[] energyDrinkB) {
        long a1 = 0; // best total if we drank A in the last hour
        long b1 = 0; // ... B in the last hour
        long a2 = 0; // the same values one hour earlier
        long b2 = 0;
        for (int i = 0; i < energyDrinkA.length; i++) {
            long a = Math.max(a1, b2) + energyDrinkA[i]; // stay on A, or switch from B (skipping an hour)
            long b = Math.max(b1, a2) + energyDrinkB[i];
            a2 = a1;
            b2 = b1;
            a1 = a;
            b1 = b;
        }
        return Math.max(a1, b1);
    }
}
