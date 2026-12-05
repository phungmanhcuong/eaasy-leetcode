class Solution {
    public List<Integer> findDuplicates(int[] nums) {
        int[] a = nums.clone();
        for (int i = 0; i < a.length; i++) {
            // send a[i] to its home index a[i] - 1 until this cell holds the right value or a copy is already home
            while (a[i] != i + 1 && a[a[i] - 1] != a[i]) {
                int home = a[i] - 1;
                int tmp = a[home];
                a[home] = a[i];
                a[i] = tmp;
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < a.length; i++) {
            if (a[i] != i + 1) {
                res.add(a[i]); // a value that could not go home: its home is taken by its twin
            }
        }
        return res;
    }
}
