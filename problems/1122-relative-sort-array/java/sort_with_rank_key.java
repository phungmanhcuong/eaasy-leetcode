class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Map<Integer, Integer> rank = new HashMap<>();
        for (int i = 0; i < arr2.length; i++) {
            rank.put(arr2[i], i);
        }
        Integer[] boxed = new Integer[arr1.length];
        for (int i = 0; i < arr1.length; i++) {
            boxed[i] = arr1[i];
        }
        int last = arr2.length; // rank of every value that is not in arr2
        Arrays.sort(boxed, (a, b) -> {
            int ra = rank.getOrDefault(a, last);
            int rb = rank.getOrDefault(b, last);
            return ra != rb ? Integer.compare(ra, rb) : Integer.compare(a, b);
        });
        int[] res = new int[boxed.length];
        for (int i = 0; i < res.length; i++) {
            res[i] = boxed[i];
        }
        return res;
    }
}
