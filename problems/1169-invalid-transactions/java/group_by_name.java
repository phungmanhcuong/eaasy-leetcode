class Solution {
    public List<String> invalidTransactions(String[] transactions) {
        int n = transactions.length;
        String[] name = new String[n];
        int[] time = new int[n];
        int[] amount = new int[n];
        String[] city = new String[n];
        Map<String, List<Integer>> byName = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String[] parts = transactions[i].split(",");
            name[i] = parts[0];
            time[i] = Integer.parseInt(parts[1]);
            amount[i] = Integer.parseInt(parts[2]);
            city[i] = parts[3];
            byName.computeIfAbsent(name[i], k -> new ArrayList<>()).add(i);
        }
        List<String> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            boolean invalid = amount[i] > 1000;
            for (int j : byName.get(name[i])) {
                if (invalid) {
                    break;
                }
                // another transaction of the same person, elsewhere, at most an hour away
                invalid = !city[j].equals(city[i]) && Math.abs(time[j] - time[i]) <= 60;
            }
            if (invalid) {
                res.add(transactions[i]);
            }
        }
        return res;
    }
}
