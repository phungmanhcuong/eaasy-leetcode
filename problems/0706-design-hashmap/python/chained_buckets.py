class MyHashMap:
    SIZE = 1009

    def __init__(self):
        self.buckets = [[] for _ in range(self.SIZE)]  # each entry is [key, value]

    def put(self, key: int, value: int) -> None:
        bucket = self.buckets[key % self.SIZE]
        for entry in bucket:
            if entry[0] == key:
                entry[1] = value  # the key exists: overwrite
                return
        bucket.append([key, value])

    def get(self, key: int) -> int:
        for k, v in self.buckets[key % self.SIZE]:
            if k == key:
                return v
        return -1

    def remove(self, key: int) -> None:
        bucket = self.buckets[key % self.SIZE]
        for i, entry in enumerate(bucket):
            if entry[0] == key:
                del bucket[i]
                return
