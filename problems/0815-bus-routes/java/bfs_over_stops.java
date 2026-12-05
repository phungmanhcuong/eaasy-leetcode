class Solution {
    public int numBusesToDestination(int[][] routes, int source, int target) {
        if (source == target) {
            return 0;
        }
        Map<Integer, List<Integer>> routesAt = new HashMap<>(); // stop -> routes that serve it
        for (int r = 0; r < routes.length; r++) {
            for (int stop : routes[r]) {
                routesAt.computeIfAbsent(stop, k -> new ArrayList<>()).add(r);
            }
        }
        boolean[] usedRoute = new boolean[routes.length];
        Set<Integer> seenStop = new HashSet<>();
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(source);
        seenStop.add(source);
        for (int buses = 1; !queue.isEmpty(); buses++) {
            for (int i = queue.size(); i > 0; i--) {
                int stop = queue.poll();
                for (int r : routesAt.getOrDefault(stop, Collections.emptyList())) {
                    if (usedRoute[r]) {
                        continue; // a route is expanded once: all its stops are already known
                    }
                    usedRoute[r] = true;
                    for (int next : routes[r]) {
                        if (next == target) {
                            return buses;
                        }
                        if (seenStop.add(next)) {
                            queue.add(next);
                        }
                    }
                }
            }
        }
        return -1;
    }
}
