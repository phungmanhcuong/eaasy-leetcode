class Solution:
    def splitMessage(self, message: str, limit: int) -> List[str]:
        n = len(message)
        digits_so_far = 0  # total digits of 1..k
        for k in range(1, n + 1):
            k_len = len(str(k))
            digits_so_far += k_len
            if 3 + 2 * k_len >= limit:
                break  # even "<k/k>" leaves no room for a letter
            if k * (limit - 3 - k_len) - digits_so_far >= n:  # letters k parts can carry
                parts, idx = [], 0
                for a in range(1, k + 1):
                    tag = f"<{a}/{k}>"
                    take = limit - len(tag)
                    parts.append(message[idx : idx + take] + tag)
                    idx += take
                return parts
        return []
