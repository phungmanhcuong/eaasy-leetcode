class Solution {
    public long maxWeight(int[] pizzas) {
        int[] a = pizzas.clone();
        Arrays.sort(a); // small to large; we read it from the end
        int n = a.length;
        int days = n / 4;
        int odd = (days + 1) / 2;
        int even = days / 2;
        long total = 0;
        int idx = n - 1;
        for (int d = 0; d < odd; d++) {
            total += a[idx--]; // odd days gain their largest pizza
        }
        for (int d = 0; d < even; d++) {
            idx--; // the largest left goes to waste as Z on an even day
            total += a[idx--]; // we gain Y, the second largest
        }
        return total;
    }
}
