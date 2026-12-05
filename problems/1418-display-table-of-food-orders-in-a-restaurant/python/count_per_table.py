class Solution:
    def displayTable(self, orders: List[List[str]]) -> List[List[str]]:
        foods = sorted({food for _, _, food in orders})  # food names in alphabetical order
        tables = defaultdict(Counter)  # table number -> food -> count
        for _, table, food in orders:
            tables[int(table)][food] += 1
        res = [["Table"] + foods]
        for table in sorted(tables):  # tables in numeric order
            res.append([str(table)] + [str(tables[table][f]) for f in foods])
        return res
