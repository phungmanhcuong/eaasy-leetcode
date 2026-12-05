class Solution {
    public List<Integer> largestDivisibleSubset(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        int[] len = new int[n]; // len[i]: size of the largest chain whose largest element is a[i]
        int[] prev = new int[n]; // the element before a[i] in that chain, or -1
        int bestEnd = 0;
        for (int i = 0; i < n; i++) {
            len[i] = 1;
            prev[i] = -1;
            for (int j = 0; j < i; j++) {
                if (a[i] % a[j] == 0 && len[j] + 1 > len[i]) {
                    len[i] = len[j] + 1; // a[i] is a multiple of the chain's largest element, hence of all of them
                    prev[i] = j;
                }
            }
            if (len[i] > len[bestEnd]) {
                bestEnd = i;
            }
        }
        LinkedList<Integer> res = new LinkedList<>();
        for (int i = bestEnd; i != -1; i = prev[i]) {
            res.addFirst(a[i]);
        }
        return res;
    }
}
