class MovieRentingSystem {
    // a copy is {price, shop, movie}; cheaper first, then the smaller shop, then the smaller movie
    private static final Comparator<int[]> ORDER = (a, b) ->
        a[0] != b[0] ? a[0] - b[0] : a[1] != b[1] ? a[1] - b[1] : a[2] - b[2];
    private final Map<Integer, TreeSet<int[]>> unrented = new HashMap<>(); // movie -> copies in shops
    private final TreeSet<int[]> rented = new TreeSet<>(ORDER);
    private final Map<Long, Integer> price = new HashMap<>(); // (shop, movie) -> price

    public MovieRentingSystem(int n, int[][] entries) {
        for (int[] e : entries) {
            price.put(key(e[0], e[1]), e[2]);
            unrented.computeIfAbsent(e[1], m -> new TreeSet<>(ORDER)).add(new int[] {e[2], e[0], e[1]});
        }
    }

    public List<Integer> search(int movie) {
        List<Integer> shops = new ArrayList<>();
        for (int[] c : unrented.getOrDefault(movie, new TreeSet<>(ORDER))) {
            if (shops.size() == 5) {
                break;
            }
            shops.add(c[1]);
        }
        return shops;
    }

    public void rent(int shop, int movie) {
        int[] c = {price.get(key(shop, movie)), shop, movie};
        unrented.get(movie).remove(c); // the comparator finds the equal copy
        rented.add(c);
    }

    public void drop(int shop, int movie) {
        int[] c = {price.get(key(shop, movie)), shop, movie};
        rented.remove(c);
        unrented.get(movie).add(c);
    }

    public List<List<Integer>> report() {
        List<List<Integer>> res = new ArrayList<>();
        for (int[] c : rented) {
            if (res.size() == 5) {
                break;
            }
            res.add(List.of(c[1], c[2]));
        }
        return res;
    }

    private long key(int shop, int movie) {
        return (long) shop * 1_000_001 + movie;
    }
}
