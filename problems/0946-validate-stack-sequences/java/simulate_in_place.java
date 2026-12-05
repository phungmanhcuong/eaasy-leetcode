class Solution {
    public boolean validateStackSequences(int[] pushed, int[] popped) {
        int[] stack = pushed.clone(); // cells [0, size) hold the stack; in an interview: pushed itself
        int size = 0;
        int next = 0;
        for (int value : pushed) {
            stack[size++] = value; // writes never overtake the read position
            while (size > 0 && stack[size - 1] == popped[next]) {
                size--;
                next++;
            }
        }
        return size == 0;
    }
}
