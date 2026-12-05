class FoodRatings {
    private final Map<String, Integer> rating = new HashMap<>();
    private final Map<String, String> cuisineOf = new HashMap<>();
    private final Map<String, TreeSet<String>> byCuisine = new HashMap<>();

    public FoodRatings(String[] foods, String[] cuisines, int[] ratings) {
        for (int i = 0; i < foods.length; i++) {
            rating.put(foods[i], ratings[i]);
            cuisineOf.put(foods[i], cuisines[i]);
        }
        for (int i = 0; i < foods.length; i++) {
            byCuisine.computeIfAbsent(cuisines[i], k -> new TreeSet<>((a, b) -> { // best first
                int ra = rating.get(a);
                int rb = rating.get(b);
                return ra != rb ? rb - ra : a.compareTo(b);
            })).add(foods[i]);
        }
    }

    public void changeRating(String food, int newRating) {
        TreeSet<String> set = byCuisine.get(cuisineOf.get(food));
        set.remove(food); // remove while the old rating still decides its place
        rating.put(food, newRating);
        set.add(food);
    }

    public String highestRated(String cuisine) {
        return byCuisine.get(cuisine).first();
    }
}
