class Solution {
    public List<String> findHighAccessEmployees(List<List<String>> access_times) {
        Map<String, List<Integer>> times = new HashMap<>(); // employee -> minutes since midnight
        for (List<String> a : access_times) {
            String t = a.get(1);
            int minutes = Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(2));
            times.computeIfAbsent(a.get(0), k -> new ArrayList<>()).add(minutes);
        }
        List<String> res = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> e : times.entrySet()) {
            List<Integer> t = e.getValue();
            Collections.sort(t);
            for (int i = 0; i + 2 < t.size(); i++) {
                if (t.get(i + 2) - t.get(i) < 60) { // 3 accesses within the same hour
                    res.add(e.getKey());
                    break;
                }
            }
        }
        return res;
    }
}
