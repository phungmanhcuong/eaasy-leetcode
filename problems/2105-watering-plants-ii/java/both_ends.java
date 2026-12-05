class Solution {
    public int minimumRefill(int[] plants, int capacityA, int capacityB) {
        int i = 0;
        int j = plants.length - 1;
        int a = capacityA;
        int b = capacityB;
        int refills = 0;
        while (i < j) {
            if (a < plants[i]) {
                a = capacityA;
                refills++;
            }
            a -= plants[i++];
            if (b < plants[j]) {
                b = capacityB;
                refills++;
            }
            b -= plants[j--];
        }
        if (i == j && Math.max(a, b) < plants[i]) {
            refills++; // the middle plant: the fuller can (Alice on a tie) must be refilled
        }
        return refills;
    }
}
