class Solution {
    public boolean canFormArray(int[] arr, int[][] pieces) {
        Map<Integer, int[]> byFirst = new HashMap<>(); // numbers are all different
        for (int[] p : pieces) {
            byFirst.put(p[0], p);
        }
        int i = 0;
        while (i < arr.length) {
            int[] p = byFirst.get(arr[i]); // the only piece that can start here
            if (p == null) {
                return false;
            }
            for (int x : p) {
                if (i >= arr.length || arr[i] != x) {
                    return false;
                }
                i++;
            }
        }
        return true;
    }
}
