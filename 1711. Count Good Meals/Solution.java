class Solution {
    int mod = 1000000007;
    public int countPairs(int[] arr) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = arr.length;
        long res = 0;
        for(int num:arr) {
            int power = 1;
            for(int i=0; i<22; i++) {
                if(map.containsKey(power-num)) {
                    res += map.get(power-num);
                    res %= mod;
                }
                power *= 2;
            }
            map.put(num, map.getOrDefault(num, 0)+1);
        }
        return (int)res;
    }
}

// runtime - 19ms
class Solution {
    // allocated once, reused across all test cases
    private static final int[] cnt = new int[(1 << 20) + 1];

    public int countPairs(int[] d) {
        long pairs = 0;
        int mx = 0;                          // max of elements seen so far
        for (int x : d) {
            // smallest power of two >= x (x=0 -> 1, x=1 -> 1), branch-free
            int p = Integer.MIN_VALUE >>> (Integer.numberOfLeadingZeros(x - 1) - 1);
            for (; p - x <= mx; p <<= 1) pairs += cnt[p - x];
            cnt[x]++;
            if (x > mx) mx = x;
        }
        for (int x : d) cnt[x] = 0;          // undo only what we touched
        return (int) (pairs % 1_000_000_007);
    }
}


// runtime - 23ms
class Solution {
    public int countPairs(int[] deliciousness) {
        HashMap<Integer, Integer> store = new HashMap<>();
        for (int val: deliciousness) {
            store.put(val, store.getOrDefault(val, 0) + 1);
        }
        int[] twoPower = new int[22];

        twoPower[0] = 1;

        for (int i=1;i<22;i++) {
            twoPower[i] = twoPower[i-1] * 2;
        }

        long count = 0;

        for (int key: store.keySet()) {
            long keyCount = store.get(key);

            for (int i=0;i<22;i++) {
                if (twoPower[i] >= key) {
                    int supplement = twoPower[i] - key;
                    if (key == supplement) {
                        count += keyCount * (keyCount - 1);
                    } else {
                        long supplementCount = store.getOrDefault(supplement, 0);
                        count += keyCount * supplementCount;
                    }
                }
            }
        }
        count = count/2;

        return (int) (count % 1000000007);
    }
}


// runtime - 27ms
    // Maths
    // check for  2 power k-nums[i];
   
class Solution {
    boolean check(int num){
        return num>0 && (num&(num-1))==0;
    }
    public int countPairs(int[] d) {
        HashSet<Integer> set=new HashSet<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:d){
            set.add(num);
            map.put(num,map.getOrDefault(num,0)+1);
        }
        long ans=0;
        long mod=1000000007;
        for(int num:set){
            if(check(num)){
                long x=map.get(num);
                ans+=(x*(x-1))/2;
                ans%=mod;
            }
        }
        for(int num:set){
            for(long p=1;p<=2100000L;p*=2){
                long c=p-num;
                // if(c>Integer.MAX_VALUE || c<Integer.MIN_VALUE)
                //     continue;
                int comp=(int)c;
                if(comp!=num && num<comp && set.contains(comp)){
                    ans+=(long)map.get(num)*map.get(comp);
                    ans%=mod;
                }
            }
        }
        return (int)ans;
    }
}