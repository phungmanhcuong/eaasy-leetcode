class Solution:
    def numberOfBeams(self, bank: List[str]) -> int:
        counts = [row.count("1") for row in bank if "1" in row]  # empty rows are skipped
        return sum(a * b for a, b in zip(counts, counts[1:]))  # each pair of next rows links fully
