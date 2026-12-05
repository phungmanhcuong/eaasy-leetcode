class Solution {
    public int eatenApples(int[] apples, int[] days) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> a[0] - b[0]); // {rot day, apples left}
        int eaten = 0;
        for (int day = 0; day < apples.length || !heap.isEmpty(); day++) {
            if (day < apples.length && apples[day] > 0) {
                heap.add(new int[] {day + days[day], apples[day]});
            }
            while (!heap.isEmpty() && (heap.peek()[0] <= day || heap.peek()[1] == 0)) {
                heap.poll(); // rotten or used up
            }
            if (!heap.isEmpty()) {
                heap.peek()[1]--; // eat one from the batch that rots soonest
                eaten++;
            }
        }
        return eaten;
    }
}
