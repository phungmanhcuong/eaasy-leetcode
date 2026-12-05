class SQL:
    def __init__(self, names: List[str], columns: List[int]):
        self.columns = dict(zip(names, columns))
        self.next_id = {name: 1 for name in names}  # ids are never reused
        self.rows = {name: {} for name in names}  # dicts keep insertion order, which is id order

    def ins(self, name: str, row: List[str]) -> bool:
        if name not in self.columns or self.columns[name] != len(row):
            return False  # no such table, or the wrong number of columns
        self.rows[name][self.next_id[name]] = list(row)
        self.next_id[name] += 1
        return True

    def rmv(self, name: str, rowId: int) -> None:
        if name in self.rows:
            self.rows[name].pop(rowId, None)  # nothing happens if the row is not there

    def sel(self, name: str, rowId: int, columnId: int) -> str:
        row = self.rows.get(name, {}).get(rowId)
        if row is None or not 1 <= columnId <= len(row):
            return "<null>"
        return row[columnId - 1]  # columns are numbered from 1

    def exp(self, name: str) -> List[str]:
        return [f"{i}," + ",".join(r) for i, r in self.rows.get(name, {}).items()]  # in increasing id order
