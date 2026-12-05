class Solution {
    public List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {
        Map<String, List<String>> usedBy = new HashMap<>(); // item -> recipes that need it
        Map<String, Integer> missing = new HashMap<>(); // recipe -> ingredients not yet available
        for (int i = 0; i < recipes.length; i++) {
            missing.put(recipes[i], ingredients.get(i).size());
            for (String item : ingredients.get(i)) {
                usedBy.computeIfAbsent(item, k -> new ArrayList<>()).add(recipes[i]);
            }
        }
        Deque<String> have = new ArrayDeque<>(Arrays.asList(supplies));
        List<String> made = new ArrayList<>();
        while (!have.isEmpty()) {
            String item = have.poll();
            for (String r : usedBy.getOrDefault(item, List.of())) {
                if (missing.merge(r, -1, Integer::sum) == 0) {
                    made.add(r); // every ingredient is now available
                    have.add(r); // and the recipe itself can be used in others
                }
            }
        }
        return made;
    }
}
