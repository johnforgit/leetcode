class Solution:
    def flipLights(self, n: int, m: int) -> int:
        if m == 0 or n == 0:
            return 1
        if n == 1:
            return 2
        if n == 2:
            return 3 if m == 1 else 4
        if m == 1:
            return 4
        return 7 if m == 2 else 8
        


# runtime - 0ms
class Solution:
    def flipLights(self, n: int, presses: int) -> int:
        if presses == 0:
            return 1
        if n == 1:
            return 2
        if n == 2:
            return 3 if presses == 1 else 4
        if n >= 3:
            if presses == 1:
                return 4
            elif presses == 2:
                return 7
            else:
                return 8