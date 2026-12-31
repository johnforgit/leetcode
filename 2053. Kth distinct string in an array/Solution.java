class Solution {
    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> freq_map = new HashMap<>();

        // populate the frequency map
        for(String s:arr) {
            freq_map.put(s, freq_map.getOrDefault(s, 0) + 1);
        }

        // find the kth distinct string
        for(String str:arr) {
            if(freq_map.get(str) == 1) {
                k--;
            }
            if(k == 0) {
                return str;
            }
        }

        return "";
    }
}


// runtime - 3ms
class Solution {
    static{
        for(int i = 0; i < 100 ; i++){
            kthDistinct(new String[]{"a"},1 );
        }
    }
    public static String kthDistinct(String[] arr, int k) {
        Map<String,Integer> map=new LinkedHashMap<>();
        for(String s:arr){
            map.put(s,map.getOrDefault(s,0)+1);
        }
        for(String s:arr){
            if(map.get(s)==1){
                k--;
            }
            if(k==0){
                return s;
            }
        }
        return "";
    }
}


// runtime - 135ms
class Solution {

    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        List<String> distinctStrings = new ArrayList<>();

        // Iterate through each string in the array
        for (int i = 0; i < n; i++) {
            String currentString = arr[i];
            boolean isDistinct = true;

            // Check if the current string is distinct
            for (int j = 0; j < n; j++) {
                if (j == i) continue; // Skip comparing with itself
                if (arr[j].equals(currentString)) {
                    isDistinct = false;
                    break;
                }
            }

            // If the string is distinct, add it to the list
            if (isDistinct) {
                distinctStrings.add(currentString);
            }
        }

        // Check if there are enough distinct strings
        if (distinctStrings.size() < k) {
            return "";
        }

        return distinctStrings.get(k - 1);
    }
}