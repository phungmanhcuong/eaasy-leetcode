class ParkingSystem {
    private final int[] free; // free[1], free[2], free[3]: spaces left for big, medium, small cars

    public ParkingSystem(int big, int medium, int small) {
        free = new int[] {0, big, medium, small};
    }

    public boolean addCar(int carType) {
        if (free[carType] == 0) {
            return false;
        }
        free[carType]--;
        return true;
    }
}
