class Solution {
    public String[] findRestaurant(String[] list1, String[] list2) {
        Map<String, Integer> indexIn1 = new HashMap<>();
        for (int i = 0; i < list1.length; i++) {
            indexIn1.put(list1[i], i);
        }
        List<String> res = new ArrayList<>();
        int best = Integer.MAX_VALUE;
        for (int j = 0; j < list2.length && j <= best; j++) { // beyond `best` no sum can win or tie
            Integer i = indexIn1.get(list2[j]);
            if (i == null) {
                continue;
            }
            if (i + j < best) {
                best = i + j;
                res.clear(); // a strictly smaller sum: the earlier answers are beaten
                res.add(list2[j]);
            } else if (i + j == best) {
                res.add(list2[j]);
            }
        }
        return res.toArray(new String[0]);
    }
}
