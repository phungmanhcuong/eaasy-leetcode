import java.util.function.IntPredicate;

/** Smallest x in [lo, hi] with ok(x) true, or hi + 1 if none. ok must be false ... false, true ... true. */
final class BinarySearch {
    static int firstTrue(int lo, int hi, IntPredicate ok) {
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (ok.test(mid)) {
                hi = mid - 1; // mid works: the answer is mid or smaller
            } else {
                lo = mid + 1; // mid fails: the answer is bigger
            }
        }
        return lo;
    }
}
