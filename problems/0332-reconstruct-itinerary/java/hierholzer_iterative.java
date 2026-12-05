class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> flights = new HashMap<>();
        for (List<String> t : tickets) {
            flights.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).add(t.get(1));
        }
        LinkedList<String> route = new LinkedList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push("JFK");
        while (!stack.isEmpty()) {
            PriorityQueue<String> next = flights.get(stack.peek());
            if (next != null && !next.isEmpty()) {
                stack.push(next.poll()); // keep flying along the smallest remaining ticket
            } else {
                route.addFirst(stack.pop()); // stuck: this airport comes last among what is still unplaced
            }
        }
        return route;
    }
}
