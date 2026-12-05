class Solution:
    def invalidTransactions(self, transactions: List[str]) -> List[str]:
        parsed = []
        by_name = defaultdict(list)
        for text in transactions:
            name, time, amount, city = text.split(",")
            parsed.append((name, int(time), int(amount), city))
            by_name[name].append((int(time), city))
        res = []
        for text, (name, time, amount, city) in zip(transactions, parsed):
            # too large, or another transaction of the same person elsewhere at most an hour away
            if amount > 1000 or any(c != city and abs(t - time) <= 60 for t, c in by_name[name]):
                res.append(text)
        return res
