class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }
        int n = routes.length;
        List<Set<Integer>> stops = new ArrayList<>();
        for (int[] route : routes) {
            Set<Integer> set = new HashSet<>();
            for (int s : route) {
                set.add(s);
            }
            stops.add(set);
        }
        List<List<Integer>> adj = new ArrayList<>(); // routes that share at least one stop
        for (int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                Set<Integer> small = stops.get(i).size() <= stops.get(j).size() ? stops.get(i) : stops.get(j);
                Set<Integer> large = small == stops.get(i) ? stops.get(j) : stops.get(i);
                for (int s : small) {
                    if (large.contains(s)) {
                        adj.get(i).add(j);
                        adj.get(j).add(i);
                        break;
                    }
                }
            }
        }
        int[] dist = new int[n]; // buses taken when riding this route; 0 = not reached
        Deque<Integer> queue = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            if (stops.get(i).contains(source)) {
                dist[i] = 1;
                queue.add(i);
            }
        }
        while (!queue.isEmpty()) {
            int r = queue.poll();
            if (stops.get(r).contains(target)) {
                return dist[r];
            }
            for (int next : adj.get(r)) {
                if (dist[next] == 0) {
                    dist[next] = dist[r] + 1;
                    queue.add(next);
                }
            }
        }
        return -1;
    }
}
