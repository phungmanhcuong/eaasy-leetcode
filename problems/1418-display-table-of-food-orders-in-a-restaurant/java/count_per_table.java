class Solution {
    public List<List<String>> displayTable(List<List<String>> orders) {
        TreeSet<String> foods = new TreeSet<>(); // food names in alphabetical order
        TreeMap<Integer, Map<String, Integer>> tables = new TreeMap<>(); // table number -> food -> count
        for (List<String> o : orders) {
            foods.add(o.get(2));
            tables.computeIfAbsent(Integer.parseInt(o.get(1)), t -> new HashMap<>())
                .merge(o.get(2), 1, Integer::sum);
        }
        List<List<String>> res = new ArrayList<>();
        List<String> header = new ArrayList<>();
        header.add("Table");
        header.addAll(foods);
        res.add(header);
        for (Map.Entry<Integer, Map<String, Integer>> e : tables.entrySet()) { // tables in numeric order
            List<String> row = new ArrayList<>();
            row.add(String.valueOf(e.getKey()));
            for (String f : foods) {
                row.add(String.valueOf(e.getValue().getOrDefault(f, 0)));
            }
            res.add(row);
        }
        return res;
    }
}
