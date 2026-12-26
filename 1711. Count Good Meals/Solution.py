class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        ans = 0
        freq = {}
        for e in deliciousness:
            for i in range(22):
                power = 1 << i
                if(power - e) in freq:
                    ans += freq[power - e]
            freq[e] = freq.get(e,0) + 1
        
        return ans%1000000007
        
        
# runtime - 48ms
# POWS2 = {1}
# p2 = 1
# while p2 < 2 ** 23:
#     POWS2.add(p2 := p2 * 2)

# (di xor dj).bit_count() == 1

class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        cnt = Counter(deliciousness)
        ans, zeros = 0, cnt.pop(0, 0)
        for x, c in cnt.items():
            y = (1 << x.bit_length()) - x
            if y == x:
                ans += c * (c - 1) // 2 + zeros * c
            else:
                ans += c * cnt.get(y, 0)

        return ans % (10**9 + 7)

        # ans, seen = 0, Counter()
        # for x in deliciousness:
        #     ans += sum(seen[p2 - x] for p2 in POWS2)
        #     seen[x] += 1
        # return ans % (10**9 + 7)
        
        
        
# runtime - 69ms

from collections import Counter
import math 
class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        MOD = 10 ** 9 + 7
        res = 0 
        freq = Counter(deliciousness)
   
        for key, val in sorted(freq.items()): 
            
            if key.bit_count() == 1: 
                res = (res + math.comb(val, 2) + freq[0] * val) % MOD
            elif key != 0: 
                need = 2 ** math.ceil(math.log(key, 2)) - key 

                res = (res + freq[need] * val) % MOD
     

        return res 



# runtime - 90ms

from collections import Counter
import math 
class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        MOD = 10 ** 9 + 7
        res = 0 
        freq = Counter(deliciousness)
   
        for key, val in sorted(freq.items()): 
            
            if key.bit_count() == 1: 
                res = (res + math.comb(val, 2) + freq[0] * val) % MOD
            elif key != 0: 
                need = 2 ** math.ceil(math.log(key, 2)) - key 

                res = (res + freq[need] * val) % MOD
     

        return res 


# runtime - 111ms
class Solution:
    def countPairs(self, deliciousness: list[int]) -> int:
        cnt = Counter(deliciousness)
        seen = set()
        res = 0

        for num in sorted(cnt):
            target = 1
            while target < num:
                target *= 2

            prev = target - num

            while prev <= num:
                if prev == num:
                    res += cnt[num] * (cnt[num] - 1) // 2
                elif prev in seen:
                    res += cnt[prev] * cnt[num]
                
                target *= 2
                prev = target - num
            
            seen.add(num)

        return res % (10 ** 9 + 7)