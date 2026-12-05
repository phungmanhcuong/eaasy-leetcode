class Solution:
    def countComponents(self, nums: List[int], threshold: int) -> int:
        parent = list(range(threshold + 1))

        def find(x: int) -> int:
            while parent[x] != x:
                parent[x] = parent[parent[x]]
                x = parent[x]
            return x

        alone = 0
        for x in nums:
            if x > threshold:
                alone += 1  # its lcm with anything is too big
                continue
            for v in range(2 * x, threshold + 1, x):
                parent[find(x)] = find(v)  # x and any other divisor of v are joined through v
        return len({find(x) for x in nums if x <= threshold}) + alone
