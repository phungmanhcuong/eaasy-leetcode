def _exists(num):
    limit = 2 ** 31 - 1
    n = len(num)
    for i in range(1, min(10, n) + 1):
        if i > 1 and num[0] == "0":
            break
        for j in range(i + 1, min(i + 10, n) + 1):
            if j - i > 1 and num[i] == "0":
                break
            a, b = int(num[:i]), int(num[i:j])
            if a > limit or b > limit:
                continue
            pos, count = j, 2
            while pos < n:
                c = a + b
                s = str(c)
                if c > limit or not num.startswith(s, pos):
                    break
                pos += len(s)
                a, b = b, c
                count += 1
            if pos == n and count >= 3:
                return True
    return False


def check(args, expected, actual):
    """Any valid split is accepted; [] exactly when no split exists."""
    num = args[0]
    if not _exists(num):
        return actual == []
    if not isinstance(actual, list) or len(actual) < 3:
        return False
    if any(not isinstance(x, int) or x < 0 or x > 2 ** 31 - 1 for x in actual):
        return False
    if "".join(map(str, actual)) != num:
        return False  # also rules out leading zeros: str() never writes them
    return all(actual[i] + actual[i + 1] == actual[i + 2] for i in range(len(actual) - 2))
