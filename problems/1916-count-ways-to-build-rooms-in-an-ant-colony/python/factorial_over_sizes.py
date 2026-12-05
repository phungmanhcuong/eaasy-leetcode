class Solution:
    def waysToBuildRooms(self, prevRoom: List[int]) -> int:
        mod = 1_000_000_007
        n = len(prevRoom)
        size = [1] * n
        children = [0] * n
        for p in prevRoom[1:]:
            children[p] += 1
        ready = deque(i for i in range(n) if children[i] == 0)  # rooms whose children are all counted
        while ready:  # children before parents, without recursion
            v = ready.popleft()
            if v:
                p = prevRoom[v]
                size[p] += size[v]
                children[p] -= 1
                if children[p] == 0:
                    ready.append(p)
        fact = 1
        for i in range(2, n + 1):
            fact = fact * i % mod
        product = 1
        for s in size:
            product = product * s % mod
        return fact * pow(product, mod - 2, mod) % mod  # n! / (product of subtree sizes)
