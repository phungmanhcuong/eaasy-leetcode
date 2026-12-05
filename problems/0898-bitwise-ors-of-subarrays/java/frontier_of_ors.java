class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> all = new HashSet<>();
        Set<Integer> ending = new HashSet<>(); // ORs of the subarrays that end at the previous index
        for (int x : arr) {
            Set<Integer> next = new HashSet<>();
            next.add(x); // the subarray consisting of x alone
            for (int v : ending) {
                next.add(v | x); // every earlier subarray extended by x
            }
            all.addAll(next);
            ending = next;
        }
        return all.size();
    }
}
