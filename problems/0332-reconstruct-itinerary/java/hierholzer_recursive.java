class Solution {
    private final Map<String, PriorityQueue<String>> flights = new HashMap<>(); // airport -> destinations, smallest first
    private final LinkedList<String> route = new LinkedList<>();

    public List<String> findItinerary(List<List<String>> tickets) {
        for (List<String> t : tickets) {
            flights.computeIfAbsent(t.get(0), k -> new PriorityQueue<>()).add(t.get(1));
        }
        visit("JFK");
        return route;
    }

    private void visit(String airport) {
        PriorityQueue<String> next = flights.get(airport);
        while (next != null && !next.isEmpty()) {
            visit(next.poll()); // use the smallest remaining ticket
        }
        route.addFirst(airport); // no ticket left here: the airport is placed, from the end of the route backwards
    }
}
