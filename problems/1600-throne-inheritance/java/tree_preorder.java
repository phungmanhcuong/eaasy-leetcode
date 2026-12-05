class ThroneInheritance {
    private final String king;
    private final Map<String, List<String>> children = new HashMap<>(); // in birth order
    private final Set<String> dead = new HashSet<>();

    public ThroneInheritance(String kingName) {
        king = kingName;
    }

    public void birth(String parentName, String childName) {
        children.computeIfAbsent(parentName, p -> new ArrayList<>()).add(childName);
    }

    public void death(String name) {
        dead.add(name); // keep them in the tree: their children still inherit through them
    }

    public List<String> getInheritanceOrder() {
        List<String> order = new ArrayList<>();
        Deque<String> stack = new ArrayDeque<>();
        stack.push(king);
        while (!stack.isEmpty()) { // pre-order: a person, then each child's whole family, oldest first
            String person = stack.pop();
            if (!dead.contains(person)) {
                order.add(person);
            }
            List<String> kids = children.getOrDefault(person, List.of());
            for (int i = kids.size() - 1; i >= 0; i--) {
                stack.push(kids.get(i)); // pushed youngest first so the oldest comes out first
            }
        }
        return order;
    }
}
