/** LeetCode's hidden interface: a function that increases strictly in both arguments. */
class CustomFunction {
    private final int id;
    int calls = 0;

    CustomFunction(int id) {
        this.id = id;
    }

    public int f(int x, int y) {
        calls++;
        switch (id) {
            case 1: return x + y;
            case 2: return x * y;
            case 3: return x * x + y;
            case 4: return x + y * y;
            case 5: return x * x + y * y;
            case 6: return (x + y) * (x + y);
            case 7: return x * x * x + y * y * y;
            case 8: return x * x * y;
            default: return x * y * y;
        }
    }
}
