class MyHashSet:
    SIZE = 1009  # a prime number of buckets spreads the keys

    def __init__(self):
        self.buckets = [[] for _ in range(self.SIZE)]

    def add(self, key: int) -> None:
        bucket = self.buckets[key % self.SIZE]
        if key not in bucket:
            bucket.append(key)

    def remove(self, key: int) -> None:
        bucket = self.buckets[key % self.SIZE]
        if key in bucket:
            bucket.remove(key)

    def contains(self, key: int) -> bool:
        return key in self.buckets[key % self.SIZE]
