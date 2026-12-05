class Solution {
    public List<Integer> peopleIndexes(List<List<String>> favoriteCompanies) {
        int n = favoriteCompanies.size();
        List<Set<String>> sets = new ArrayList<>();
        for (List<String> f : favoriteCompanies) {
            sets.add(new HashSet<>(f));
        }
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean inside = false;
            for (int j = 0; j < n && !inside; j++) {
                // lists are all different, so a subset of another list is a strictly smaller one
                inside = i != j && sets.get(j).size() > sets.get(i).size() && sets.get(j).containsAll(sets.get(i));
            }
            if (!inside) {
                res.add(i);
            }
        }
        return res;
    }
}
