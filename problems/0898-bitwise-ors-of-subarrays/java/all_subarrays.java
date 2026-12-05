class Solution {
    public int subarrayBitwiseORs(int[] arr) {
        Set<Integer> all = new HashSet<>();
        for (int start = 0; start < arr.length; start++) {
            int value = 0;
            for (int end = start; end < arr.length; end++) {
                value |= arr[end];
                all.add(value);
            }
        }
        return all.size();
    }
}
