class Solution {
    public int minProcessingTime(List<Integer> processorTime, List<Integer> tasks) {
        List<Integer> p = new ArrayList<>(processorTime);
        List<Integer> t = new ArrayList<>(tasks);
        Collections.sort(p); // free earliest first
        t.sort(Collections.reverseOrder()); // longest first
        int finish = 0;
        for (int i = 0; i < p.size(); i++) {
            finish = Math.max(finish, p.get(i) + t.get(4 * i)); // its longest task decides when it is done
        }
        return finish;
    }
}
