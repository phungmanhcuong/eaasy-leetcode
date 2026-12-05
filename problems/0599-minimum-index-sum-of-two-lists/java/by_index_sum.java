class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        List<String> res = new ArrayList<>();
        for (int sum = 0; sum < list1.length + list2.length - 1; sum++) {
            for (int i = 0; i <= sum; i++) { // all index pairs (i, sum - i)
                int j = sum - i;
                if (i < list1.length && j < list2.length && list1[i].equals(list2[j])) {
                    res.add(list1[i]);
                }
            }
            if (!res.isEmpty()) {
                break; // the smallest sum with a match
            }
        }
        return res.toArray(new String[0]);
    }
}
