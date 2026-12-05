class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stack = new ArrayDeque<>(); // survivors so far, in order
        for (int a : asteroids) {
            boolean alive = true;
            // a collision needs a right-mover on top and a left-mover arriving
            while (alive && a < 0 && !stack.isEmpty() && stack.peek() > 0) {
                int top = stack.peek();
                if (top < -a) {
                    stack.pop(); // the top is smaller: it explodes, the newcomer goes on
                } else {
                    if (top == -a) {
                        stack.pop(); // equal: both explode
                    }
                    alive = false;
                }
            }
            if (alive) {
                stack.push(a);
            }
        }
        int[] res = new int[stack.size()];
        for (int i = res.length - 1; i >= 0; i--) {
            res[i] = stack.pop();
        }
        return res;
    }
}
