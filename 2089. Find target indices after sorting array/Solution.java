class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        // brute force approach
        /*
        Arrays.sort(nums);
        List<Integer> res = new ArrayList<>();
        for(int i=0; i<nums.length; i++) {
            if(nums[i] == target)
                res.add(i);
        }
        return res;
        */

		// runtime is 1 ms
        int cnt1 = 0; // no of elements less than target
        int cnt2 = 0; // no of elements equal to target
        List<Integer> res = new ArrayList<>();

        for(int num:nums) {
            if(num < target) {
                cnt1++;
            } else if(num == target) {
                cnt2++;
            }
        }

        for(int i= cnt1; i<cnt1+cnt2; i++) {
            res.add(i);
        }
        
        return res;

    }
}


// runtime - 0ms
class Solution {
    public List<Integer> targetIndices(int[] nums, int target) {
        int less = 0;
        int equal = 0;

        for (int num : nums) {
            if (num < target) {
                less++;
            } else if (num == target) {
                equal++;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < equal; i++) {
            result.add(less + i);
        }
        return result;
    }
}