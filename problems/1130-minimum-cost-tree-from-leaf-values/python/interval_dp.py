class Solution:
    def mctFromLeafValues(self, arr: List[int]) -> int:
        @cache
        def solve(i: int, j: int) -> Tuple[int, int]:
            """(smallest sum of the non-leaf nodes of a tree over arr[i..j], largest leaf in arr[i..j])."""
            if i == j:
                return 0, arr[i]
            best = inf
            for k in range(i, j):  # left subtree arr[i..k], right subtree arr[k+1..j]
                left_cost, left_max = solve(i, k)
                right_cost, right_max = solve(k + 1, j)
                best = min(best, left_cost + right_cost + left_max * right_max)
            return best, max(arr[i : j + 1])

        return solve(0, len(arr) - 1)[0]
