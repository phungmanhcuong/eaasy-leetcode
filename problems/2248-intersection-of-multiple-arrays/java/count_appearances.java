class Solution {
    public List<Integer> intersection(int[][] nums) {
        int[] count = new int[1001]; // in how many arrays each value appears
        for (int[] arr : nums) {
            for (int x : arr) {
                count[x]++; // values are distinct inside one array
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int v = 1; v <= 1000; v++) {
            if (count[v] == nums.length) {
                res.add(v); // in increasing order already
            }
        }
        return res;
    }
}
