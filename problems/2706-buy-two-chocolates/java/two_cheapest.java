class Solution {
    public int buyChoco(int[] prices, int money) {
        int a = Integer.MAX_VALUE; // the cheapest
        int b = Integer.MAX_VALUE; // the second cheapest
        for (int p : prices) {
            if (p < a) {
                b = a;
                a = p;
            } else if (p < b) {
                b = p;
            }
        }
        return a + b <= money ? money - (a + b) : money; // too expensive: keep all the money
    }
}
