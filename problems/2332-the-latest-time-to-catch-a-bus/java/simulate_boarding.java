class Solution {
    public int latestTimeCatchTheBus(int[] buses, int[] passengers, int capacity) {
        int[] b = buses.clone();
        int[] p = passengers.clone();
        Arrays.sort(b);
        Arrays.sort(p);
        Set<Integer> taken = new HashSet<>();
        for (int x : p) {
            taken.add(x);
        }
        int j = 0; // the next passenger to board
        int seats = 0;
        for (int bus : b) {
            seats = 0;
            while (seats < capacity && j < p.length && p[j] <= bus) {
                j++;
                seats++;
            }
        }
        // on the last bus: if there was room, arrive when it leaves; if full, beat its last passenger
        int t = seats < capacity ? b[b.length - 1] : p[j - 1];
        while (taken.contains(t)) {
            t--; // nobody may arrive at the same time as another passenger
        }
        return t;
    }
}
