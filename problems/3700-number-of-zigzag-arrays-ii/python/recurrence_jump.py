class Solution:
    def zigZagArrays(self, n: int, l: int, r: int) -> int:
        mod = 10**9 + 7
        m = r - l + 1
        count = 4 * m + 10  # enough terms for the recurrence
        terms = []  # terms[i]: arrays of length i + 2
        up, down = list(range(m)), [m - 1 - i for i in range(m)]
        for _ in range(count):
            terms.append((sum(up) + sum(down)) % mod)
            nu, run = [0] * m, 0
            for i in range(m):
                nu[i] = run
                run = (run + down[i]) % mod
            nd, run = [0] * m, 0
            for i in range(m - 1, -1, -1):
                nd[i] = run
                run = (run + up[i]) % mod
            up, down = nu, nd
        k = n - 2
        if k < count:
            return terms[k]

        # Berlekamp-Massey: the shortest rule terms[i] = sum rec[j] * terms[i - 1 - j]
        c, b, length, shift, last = [1], [1], 0, 1, 1
        for i in range(count):
            diff = sum(c[j] * terms[i - j] for j in range(length + 1)) % mod  # how far off the rule is
            if diff == 0:
                shift += 1
                continue
            old = c[:]
            coef = diff * pow(last, mod - 2, mod) % mod
            c += [0] * (len(b) + shift - len(c))
            for j, bj in enumerate(b):
                c[j + shift] = (c[j + shift] - coef * bj) % mod
            if 2 * length <= i:
                length, b, last, shift = i + 1 - length, old, diff, 1
            else:
                shift += 1
        rec = [(-c[j]) % mod if j < len(c) else 0 for j in range(1, length + 1)]
        d = len(rec)
        if d == 0:
            return 0

        def mul_mod(a, bb):
            prod = [0] * (2 * d)
            for i, ai in enumerate(a):
                if ai:
                    for j, bj in enumerate(bb):
                        prod[i + j] = (prod[i + j] + ai * bj) % mod
            for i in range(2 * d - 1, d - 1, -1):  # replace x^i using the recurrence
                if prod[i]:
                    for j in range(d):
                        prod[i - 1 - j] = (prod[i - 1 - j] + prod[i] * rec[j]) % mod
                    prod[i] = 0
            return prod[:d]

        result = [1] + [0] * (d - 1)
        base = [rec[0]] if d == 1 else [0, 1] + [0] * (d - 2)  # the polynomial x
        e = k
        while e:
            if e & 1:
                result = mul_mod(result, base)
            base = mul_mod(base, base)
            e >>= 1
        return sum(p * t for p, t in zip(result, terms)) % mod  # x^k mod the rule, applied to the first terms
