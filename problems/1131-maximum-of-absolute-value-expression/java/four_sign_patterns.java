class Solution {
    public int maxAbsValExpr(int[] arr1, int[] arr2) {
        int best = 0;
        int[] signs = {1, -1};
        for (int s1 : signs) {
            for (int s2 : signs) {
                int largest = Integer.MIN_VALUE;
                int smallest = Integer.MAX_VALUE;
                for (int i = 0; i < arr1.length; i++) {
                    int value = s1 * arr1[i] + s2 * arr2[i] + i; // one fixed way of opening the absolute values
                    largest = Math.max(largest, value);
                    smallest = Math.min(smallest, value);
                }
                best = Math.max(best, largest - smallest);
            }
        }
        return best;
    }
}
