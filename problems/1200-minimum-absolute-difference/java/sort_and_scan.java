class Solution {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int smallest = Integer.MAX_VALUE;
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 1; i < a.length; i++) {
            int diff = a[i] - a[i - 1];
            if (diff < smallest) {
                smallest = diff;
                res.clear(); // a new minimum: forget the pairs collected so far
            }
            if (diff == smallest) {
                res.add(Arrays.asList(a[i - 1], a[i]));
            }
        }
        return res;
    }
}
