class SnapshotArray:
    def __init__(self, length: int):
        self.snap_ids = [[0] for _ in range(length)]  # per index: the snapshots in which it was set
        self.values = [[0] for _ in range(length)]  # per index: the value at each of them
        self.snap_id = 0

    def set(self, index: int, val: int) -> None:
        if self.snap_ids[index][-1] == self.snap_id:
            self.values[index][-1] = val  # changed again before the next snapshot: the latest value counts
        else:
            self.snap_ids[index].append(self.snap_id)
            self.values[index].append(val)

    def snap(self) -> int:
        self.snap_id += 1
        return self.snap_id - 1

    def get(self, index: int, snap_id: int) -> int:
        i = bisect_right(self.snap_ids[index], snap_id) - 1  # the last entry not after the snapshot
        return self.values[index][i]
