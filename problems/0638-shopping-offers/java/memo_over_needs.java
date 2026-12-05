class Solution {
    private List<Integer> price;
    private List<List<Integer>> special;
    private final Map<List<Integer>, Integer> memo = new HashMap<>();

    public int shoppingOffers(List<Integer> price, List<List<Integer>> special, List<Integer> needs) {
        this.price = price;
        this.special = special;
        return best(needs);
    }

    /** Lowest price for exactly these quantities. */
    private int best(List<Integer> needs) {
        Integer known = memo.get(needs);
        if (known != null) {
            return known;
        }
        int n = needs.size();
        int cost = 0;
        for (int i = 0; i < n; i++) {
            cost += needs.get(i) * price.get(i); // baseline: no offers
        }
        for (List<Integer> offer : special) {
            List<Integer> rest = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                if (offer.get(i) > needs.get(i)) {
                    rest = null; // the offer contains more than is needed: buying extra items is not allowed
                    break;
                }
                rest.add(needs.get(i) - offer.get(i));
            }
            if (rest != null) {
                cost = Math.min(cost, offer.get(n) + best(rest));
            }
        }
        memo.put(needs, cost);
        return cost;
    }
}
