class Solution {
    public List<String> alertNames(String[] keyName, String[] keyTime) {
        Map<String, List<Integer>> times = new HashMap<>(); // name -> uses in minutes after midnight
        for (int i = 0; i < keyName.length; i++) {
            String t = keyTime[i];
            int minutes = Integer.parseInt(t.substring(0, 2)) * 60 + Integer.parseInt(t.substring(3));
            times.computeIfAbsent(keyName[i], k -> new ArrayList<>()).add(minutes);
        }
        List<String> alerted = new ArrayList<>();
        for (Map.Entry<String, List<Integer>> e : times.entrySet()) {
            List<Integer> list = e.getValue();
            Collections.sort(list);
            for (int i = 2; i < list.size(); i++) {
                if (list.get(i) - list.get(i - 2) <= 60) { // three uses within one hour
                    alerted.add(e.getKey());
                    break;
                }
            }
        }
        Collections.sort(alerted);
        return alerted;
    }
}
