class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int steps = 0;
        int water = capacity;
        for (int i = 0; i < plants.length; i++) {
            if (water < plants[i]) {
                steps += 2 * i; // from plant i - 1 back to the river (i steps) and back again (i steps)
                water = capacity;
            }
            steps++; // one step forward to plant i
            water -= plants[i];
        }
        return steps;
    }
}
