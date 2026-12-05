class Solution {
    public int findCheapestPrice(int n, int[][] flights, int src, int dst, int k) {
        List<List<int[]>> adj = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int[] f : flights) {
            adj.get(f[0]).add(new int[] {f[1], f[2]});
        }
        int[] fewest = new int[n]; // fewest flights with which each city has been popped so far
        Arrays.fill(fewest, Integer.MAX_VALUE);
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0])); // {cost, city, flights}
        heap.add(new int[] {0, src, 0});
        while (!heap.isEmpty()) {
            int[] cur = heap.poll();
            int cost = cur[0];
            int city = cur[1];
            int used = cur[2];
            if (city == dst) {
                return cost; // popped in order of cost: the first arrival is the cheapest
            }
            if (used >= fewest[city]) {
                continue; // reached before, cheaper or equal and with no more flights: nothing new
            }
            fewest[city] = used;
            if (used == k + 1) {
                continue; // no flights left
            }
            for (int[] e : adj.get(city)) {
                heap.add(new int[] {cost + e[1], e[0], used + 1});
            }
        }
        return -1;
    }
}
