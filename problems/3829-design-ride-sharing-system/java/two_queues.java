class RideSharingSystem {
    private final Deque<Integer> riders = new ArrayDeque<>();
    private final Deque<Integer> drivers = new ArrayDeque<>();
    private final Set<Integer> waiting = new HashSet<>(); // riders still waiting (not matched, not cancelled)

    public RideSharingSystem() {
    }

    public void addRider(int riderId) {
        riders.add(riderId);
        waiting.add(riderId);
    }

    public void addDriver(int driverId) {
        drivers.add(driverId);
    }

    public int[] matchDriverWithRider() {
        while (!riders.isEmpty() && !waiting.contains(riders.peek())) {
            riders.poll(); // a cancelled rider: skip it
        }
        if (riders.isEmpty() || drivers.isEmpty()) {
            return new int[] {-1, -1};
        }
        int rider = riders.poll();
        waiting.remove(rider);
        return new int[] {drivers.poll(), rider};
    }

    public void cancelRider(int riderId) {
        waiting.remove(riderId); // its queue entry is skipped later
    }
}
