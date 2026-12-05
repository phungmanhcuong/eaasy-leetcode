class Solution {
    public int numRabbits(int[] answers) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int a : answers) {
            count.merge(a, 1, Integer::sum);
        }
        int total = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int size = e.getKey() + 1; // a rabbit answering x belongs to a group of x + 1
            int groups = (e.getValue() + size - 1) / size; // ceiling division
            total += groups * size;
        }
        return total;
    }
}
