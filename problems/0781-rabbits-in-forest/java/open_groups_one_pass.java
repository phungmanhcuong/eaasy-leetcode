class Solution {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> free = new HashMap<>(); // answer -> places still free in its open group
        int total = 0;
        for (int a : answers) {
            int left = free.getOrDefault(a, 0);
            if (left == 0) {
                total += a + 1; // open a new group of a + 1 rabbits
                free.put(a, a); // this rabbit takes one place
            } else {
                free.put(a, left - 1);
            }
        }
        return total;
    }
}
