import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

final class MonotonicStack {
    /** For each index, the index of the next strictly bigger value, or -1. */
    static int[] nextGreater(int[] nums) {
        int[] res = new int[nums.length];
        Arrays.fill(res, -1);
        Deque<Integer> stack = new ArrayDeque<>(); // indexes still waiting; values fall from bottom to top
        for (int i = 0; i < nums.length; i++) {
            while (!stack.isEmpty() && nums[stack.peek()] < nums[i]) {
                res[stack.pop()] = i;
            }
            stack.push(i);
        }
        return res;
    }

    /** Maximum of every window of size k, with a deque of indexes whose values fall. */
    static int[] windowMaxima(int[] nums, int k) {
        int[] res = new int[nums.length - k + 1];
        Deque<Integer> dq = new ArrayDeque<>();
        for (int i = 0; i < nums.length; i++) {
            while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[i]) {
                dq.pollLast(); // smaller values can never be a maximum again
            }
            dq.addLast(i);
            if (dq.peekFirst() <= i - k) {
                dq.pollFirst(); // left the window
            }
            if (i >= k - 1) {
                res[i - k + 1] = nums[dq.peekFirst()];
            }
        }
        return res;
    }
}
