/** LeetCode's hidden interface: read-only access to the mountain array, with the calls counted. */
class MountainArray {
    private final int[] values;
    int calls = 0;

    MountainArray(int[] values) {
        this.values = values;
    }

    public int get(int index) {
        calls++;
        return values[index];
    }

    public int length() {
        return values.length;
    }
}
