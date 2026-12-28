class Solution {
    public String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for(int i=0; i<nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }
        Arrays.sort(strs, (a,b) -> (b+a).compareTo(a+b));

        if("0".equals(strs[0])) return "0";
        return String.join("",strs);
    }
}


// runtime - 1ms
class Solution {
    public String largestNumber(int[] nums) {
        int n = nums.length;
        String[] strs = new String[n];
        int totalLen = 0;
        boolean allZero = true;

        for (int i = 0; i < n; i++) {
            String s = Integer.toString(nums[i]);
            strs[i] = s;
            totalLen += s.length();
            if (nums[i] != 0) {
                allZero = false;
            }
        }
        if (allZero) {
            return "0";
        }
        String[] aux = new String[n];
        mergeSort(strs, aux, 0, n - 1);
        char[] out = new char[totalLen];
        int pos = 0;
        for (int i = 0; i < n; i++) {
            String s = strs[i];
            int len = s.length();
            s.getChars(0, len, out, pos);
            pos += len;
        }
        return new String(out);
    }
    private void mergeSort(String[] a, String[] aux, int lo, int hi) {
        if (lo >= hi) {
            return;
        }
        int mid = lo + ((hi - lo) >>> 1);
        mergeSort(a, aux, lo, mid);
        mergeSort(a, aux, mid + 1, hi);

        if (compareConcat(a[mid], a[mid + 1]) <= 0) {
            return;
        }
        int i = lo;
        int j = mid + 1;
        int k = lo;
        while (i <= mid && j <= hi) {
            if (compareConcat(a[i], a[j]) <= 0) {
                aux[k++] = a[i++];
            } else {
                aux[k++] = a[j++];
            }
        }
        while (i <= mid) {
            aux[k++] = a[i++];
        }
        while (j <= hi) {
            aux[k++] = a[j++];
        }
        System.arraycopy(aux, lo, a, lo, hi - lo + 1);
    }
    private int compareConcat(String first, String second) {
        int len1 = first.length();
        int len2 = second.length();
        int total = len1 + len2;

        for (int i = 0; i < total; i++) {
            char c1 = (i < len1) ? first.charAt(i) : second.charAt(i - len1);
            char c2 = (i < len2) ? second.charAt(i) : first.charAt(i - len2);
            if (c1 != c2) {
                return c2 - c1; 
            }
        }
        return 0;
    }
}



// runtime - 2ms
class Solution {
    public String largestNumber(int[] nums) {
        String[] strNums = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strNums[i] = String.valueOf(nums[i]);
        }

        mergeSort(strNums, 0, strNums.length - 1);

        if (strNums[0].equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        for (String num : strNums) {
            result.append(num);
        }

        return result.toString();
    }

    private void mergeSort(String[] arr, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(arr, left, mid);
        mergeSort(arr, mid + 1, right);
        merge(arr, left, mid, right);
    }

    private void merge(String[] arr, int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        String[] leftHalf = new String[n1];
        String[] rightHalf = new String[n2];

        for (int i = 0; i < n1; i++) {
            leftHalf[i] = arr[left + i];
        }
        for (int j = 0; j < n2; j++) {
            rightHalf[j] = arr[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;

        while (i < n1 && j < n2) {
            if (shouldComeFirst(leftHalf[i], rightHalf[j])) {
                arr[k++] = leftHalf[i++];
            } else {
                arr[k++] = rightHalf[j++];
            }
        }

        while (i < n1) {
            arr[k++] = leftHalf[i++];
        }

        while (j < n2) {
            arr[k++] = rightHalf[j++];
        }
    }

    // Returns true if placing string 'a' before string 'b' produces a value >= placing 'b' before 'a'
    private boolean shouldComeFirst(String a, String b) {
        int lenA = a.length();
        int lenB = b.length();
        int totalLen = lenA + lenB;

        for (int idx = 0; idx < totalLen; idx++) {
            char charAB = (idx < lenA) ? a.charAt(idx) : b.charAt(idx - lenA);
            char charBA = (idx < lenB) ? b.charAt(idx) : a.charAt(idx - lenB);

            if (charAB != charBA) {
                return charAB > charBA;
            }
        }

        // Both orders produce the exact same string (e.g., "12" and "1212")
        return true;
    }
}



// runtime - 3ms
class Solution {
    public String largestNumber(int[] nums) {
        int nums_size = nums.length;
        int temp;
        long first_number;
        long second_number;
        int pow;

        for(int i = 0; i < nums_size ; i++){
            for(int j = 0; j < nums_size - (i + 1); j++){
                if(nums[j] == 0){
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp; 
                }
                int first = nums[j];
                int second = nums[j + 1];
                pow = 1;
                while(second >= pow){
                    pow *= 10;
                }
                first_number =(long) first * pow + second;

                pow = 1;
                while(first >= pow){
                    pow *= 10;
                }

                second_number = (long)second * pow + first;

                if(second_number > first_number){
                    temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                }
            }
        }

        StringBuilder str = new StringBuilder();

        for(int i = 0 ; i < nums_size ; i++){
            if(i == 0 && nums[i] == 0){
                str.append(Integer.toString(nums[i]));
                break;
            }
            str.append(Integer.toString(nums[i]));
        }
        return str.toString();

    }
}



// runtime - 4ms
class Solution {
    public String largestNumber(int[] nums) {
        PriorityQueue<String> maxHeap = new PriorityQueue<>((a,b)->{
            int aLen = a.length(), bLen = b.length();
            int len = aLen+bLen;
            for (int i=0,j=0;i<len&&j<len;i++,j++) {
                char ca = i<aLen?a.charAt(i):b.charAt(i-aLen);
                char cb = j<bLen?b.charAt(j):a.charAt(j-bLen);
                if (ca!=cb){
                    return cb-ca;
                }
            }
            return 0;
        });
        
        for(int i=0;i<nums.length;i++) {
            int num = nums[i];
            StringBuilder sb = new StringBuilder();
            do {
                sb.append(num%10);
                num = num/10;
            } while(num>0);
            sb.reverse();
            maxHeap.offer(sb.toString());
        }
        StringBuilder resultBuilder = new StringBuilder();
        while(!maxHeap.isEmpty()) {
            resultBuilder.append(maxHeap.poll());
        }
        if (resultBuilder.charAt(0)=='0') {
            return "0";
        }
        return resultBuilder.toString();
    }

}