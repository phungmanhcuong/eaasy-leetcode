class Solution:
    def readBinaryWatch(self, turnedOn: int) -> List[str]:
        hour_value = [8, 4, 2, 1, 0, 0, 0, 0, 0, 0]
        minute_value = [0, 0, 0, 0, 32, 16, 8, 4, 2, 1]
        res = []

        def choose(led: int, left: int, hour: int, minute: int) -> None:
            """Decide the LEDs from index `led` on; `left` LEDs must still be switched on."""
            if hour > 11 or minute > 59:
                return  # not a time
            if left == 0:
                res.append(f"{hour}:{minute:02d}")
                return
            for i in range(led, 10):  # the next LED that is on
                choose(i + 1, left - 1, hour + hour_value[i], minute + minute_value[i])

        choose(0, turnedOn, 0, 0)
        return res
