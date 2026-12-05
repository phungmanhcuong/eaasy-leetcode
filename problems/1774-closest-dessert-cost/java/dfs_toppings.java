class Solution {
    private int best;
    private int target;
    private int[] toppings;

    public int closestCost(int[] baseCosts, int[] toppingCosts, int target) {
        this.target = target;
        this.toppings = toppingCosts;
        best = baseCosts[0];
        for (int base : baseCosts) {
            add(0, base);
        }
        return best;
    }

    private void add(int i, int cost) {
        int d = Math.abs(cost - target);
        int bd = Math.abs(best - target);
        if (d < bd || (d == bd && cost < best)) {
            best = cost; // closer, or equally close and cheaper
        }
        if (i == toppings.length || cost >= target) {
            return; // more toppings only move further above the target
        }
        for (int k = 0; k <= 2; k++) { // 0, 1 or 2 of this topping
            add(i + 1, cost + k * toppings[i]);
        }
    }
}
