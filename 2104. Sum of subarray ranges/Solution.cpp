class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        int n = nums.size();
        long long answer = 0;
        stack<int> stk;

        // Find the sum of all the minimum.
        for (int right = 0; right <= n; ++right) {
            while (!stk.empty() &&
                   (right == n || nums[stk.top()] >= nums[right])) {
                int mid = stk.top();
                stk.pop();
                int left = stk.empty() ? -1 : stk.top();
                answer -= (long long)nums[mid] * (right - mid) * (mid - left);
            }
            stk.push(right);
        }

        // Find the sum of all the maximum.
        stk.pop();
        for (int right = 0; right <= n; ++right) {
            while (!stk.empty() &&
                   (right == n || nums[stk.top()] <= nums[right])) {
                int mid = stk.top();
                stk.pop();
                int left = stk.empty() ? -1 : stk.top();
                answer += (long long)nums[mid] * (right - mid) * (mid - left);
            }
            stk.push(right);
        }
        return answer;
    }
};


// runtime - 0ms
class Solution {
public:
    long long subArrayRanges(vector<int>& nums) {
        stack<int> minst;
        stack<int> maxst;
        long long minsum = 0;
        long long maxsum = 0;
        int size = nums.size();
        for(int i=0; i<size; i++){
            // traverse min stack
            while(!minst.empty() && nums[minst.top()] >= nums[i]){
                int index = minst.top();
                minst.pop();

                int l = (minst.empty()) ? -1 : minst.top();
                long long contribution = (1LL * nums[index] * (i - index) * (index - l));
                minsum += contribution;
            }
            minst.push(i);

            while(!maxst.empty() && nums[maxst.top()] <= nums[i]){
                int index = maxst.top();
                maxst.pop();

                int l = (maxst.empty()) ? -1 : maxst.top();
                long long contribution = (1LL * nums[index] * (i - index) * (index - l));
                maxsum += contribution;
            }
            maxst.push(i);
        }

        while(!minst.empty()){
            int index = minst.top();
            minst.pop();
            int l = (minst.empty()) ? -1 : minst.top();
            long long contribution = (1LL * nums[index] * (size - index) * (index - l));
            minsum += contribution;
        }

        while(!maxst.empty()){
            int index = maxst.top();
            maxst.pop();
            int l = (maxst.empty()) ? -1 : maxst.top();
            long long contribution = (1LL * nums[index] * (size - index) * (index - l));
            maxsum += contribution;
        }
        return maxsum - minsum;
    }
};


// runtime - 1ms
class Solution {
public:

vector<int> findnge(vector<int>& nums){
        int n=nums.size();
        vector<int> nge(n);
        stack<int> st;
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && nums[st.top()]<=nums[i]){
                st.pop();
            }
            nge[i]=st.empty() ? n:st.top();
            st.push(i);
        }
        return nge;
    }

    vector<int> findpgee(vector<int> &nums){
        int n=nums.size();
        vector<int> pgee(n);
        stack<int> st;
        for(int i=0;i<n;i++){
            while(!st.empty() && nums[st.top()]<nums[i]){
                st.pop();
            }
            pgee[i]=st.empty() ? -1: st.top();
            st.push(i);
        }
        return pgee;
    }
    long long sumSubnumsayMaxs(vector<int>& nums) {
        int n=nums.size();
       vector<int>nge= findnge(nums);
       vector<int> pgee=findpgee(nums);
       long long total2=0;
      
       for(int i=0;i<n;i++){
        int left=i-pgee[i];
        int right=nge[i]-i;
        total2=total2+(1LL*right*left*nums[i]);

       }
       return total2;
    }



vector<int> findnse(vector<int>& nums){
        int n=nums.size();
        vector<int> nse(n);
        stack<int> st;
        for(int i=n-1;i>=0;i--){
            while(!st.empty() && nums[st.top()]>=nums[i]){
                st.pop();
            }
            nse[i]=st.empty() ? n:st.top();
            st.push(i);
        }
        return nse;
    }

    vector<int> findpsee(vector<int> &nums){
        int n=nums.size();
        vector<int> psee(n);
        stack<int> st;
        for(int i=0;i<n;i++){
            while(!st.empty() && nums[st.top()]>nums[i]){
                st.pop();
            }
            psee[i]=st.empty() ? -1: st.top();
            st.push(i);
        }
        return psee;
    }
    long long sumSubnumsayMins(vector<int>& nums) {
        int n=nums.size();
       vector<int>nse= findnse(nums);
       vector<int> psee=findpsee(nums);
       long long total1=0;
       
       for(int i=0;i<n;i++){
        int left=i-psee[i];
        int right=nse[i]-i;
        total1=total1+(1LL*right*left*nums[i]);

       }
       return total1;
    }


    long long subArrayRanges(vector<int>& nums) {
       int n=nums.size();
       long long res=sumSubnumsayMaxs(nums)-sumSubnumsayMins(nums);
       return res;
    }
};