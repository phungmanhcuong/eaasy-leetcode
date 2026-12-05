class Solution:
    def topStudents(self, positive_feedback: List[str], negative_feedback: List[str], report: List[str],
                    student_id: List[int], k: int) -> List[int]:
        good, bad = set(positive_feedback), set(negative_feedback)
        scored = []
        for text, sid in zip(report, student_id):
            words = text.split()
            points = 3 * sum(w in good for w in words) - sum(w in bad for w in words)
            scored.append((-points, sid))  # most points, then smaller id
        return [sid for _, sid in sorted(scored)[:k]]
