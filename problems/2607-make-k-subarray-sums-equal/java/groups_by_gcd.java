class Solution {
    public long makeSubKSumEqual(int[] arr, int k) {
        int n = arr.length;
        int g = gcd(n, k); // indexes that must be equal: those with the same remainder mod g
        long ops = 0;
        for (int start = 0; start < g; start++) {
            List<Integer> group = new ArrayList<>();
            for (int i = start; i < n; i += g) {
                group.add(arr[i]);
            }
            Collections.sort(group);
            int median = group.get(group.size() / 2); // the cheapest common value
            for (int x : group) {
                ops += Math.abs(x - median);
            }
        }
        return ops;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
