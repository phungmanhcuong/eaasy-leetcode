class Solution {
    public int maxIceCream(int[] costs, int coins) {
        int[] c = costs.clone();
        Arrays.sort(c);
        int bought = 0;
        for (int price : c) {
            if (price > coins) {
                break; // every later bar costs at least as much
            }
            coins -= price;
            bought++;
        }
        return bought;
    }
}
