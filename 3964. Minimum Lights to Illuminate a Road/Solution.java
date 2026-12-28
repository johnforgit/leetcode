class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];

        for(int i=0; i<n; i++) {
            int v = lights[i];
            if(v > 0) {
                diff[Math.max(0, i-v)] += 1;
                diff[(Math.min(n, i+v+1))] -= 1;
            }
        }
        diff[n] += 1;
        int isLit = 0, len=0, ans=0;
        for(int i=0; i<=n; i++) {
            isLit += diff[i];
            if(isLit > 0) {
                ans += (len + 2)/3;
                len = 0;
            } else {
                len++;
            }
        }

        return ans;
    }
}


// runtime - 7ms
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        // Difference array to efficiently mark illuminated intervals in O(1) per bulb
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);
                diff[left]++;
                diff[right + 1]--;
            }
        }

        int activeBulbs = 0;
        int additionalBulbs = 0;
        int i = 0;

        while (i < n) {
            activeBulbs += diff[i];

            if (activeBulbs == 0) {
                // Position i is dark. Place a new bulb at i + 1 so it covers [i, i + 1, i + 2].
                // We can jump straight to i + 3 while updating activeBulbs for the skipped indices.
                additionalBulbs++;

                // Maintain the running prefix sum of diff for i + 1 and i + 2
                if (i + 1 < n) {
                    activeBulbs += diff[i + 1];
                }
                if (i + 2 < n) {
                    activeBulbs += diff[i + 2];
                }
                i += 3;
            } else {
                i++;
            }
        }

        return additionalBulbs;
    }
}


// runtime - 8ms
class Solution {
    public int minLights(int[] lights) {
        int len=lights.length, remaining_light=0, streak=0, extra_bulbs=0;


        for(int i=len-1;i>=0;i--){//Backwards pass
            remaining_light=Math.max(lights[i]>0 ? lights[i]+1 : 0,--remaining_light);
            lights[i]=remaining_light;
        }

        remaining_light=0;

        for(int i=0;i<len;i++){//Forward Pass
            remaining_light=Math.max(--remaining_light,lights[i]);
            if(remaining_light>0){
                if(streak>0){
                    extra_bulbs+=streak/3+(streak%3==0? 0:1);
                    streak=0;
                }
            }else{
                streak++;
            }
        }
        return extra_bulbs+streak/3+(streak%3==0? 0:1);
    }
}