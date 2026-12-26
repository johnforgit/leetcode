class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> finalBulbs = new ArrayList<>();
        for(Integer bulb : bulbs) {
            if(finalBulbs.contains(bulb)) {
                finalBulbs.remove(bulb);
            } else {
                finalBulbs.add(bulb);
            }
        }
        Collections.sort(finalBulbs);
        return finalBulbs;
    }
}

// runtime - 2ms
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        boolean arr[]=new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int bulb=bulbs.get(i);
            arr[bulb]=!arr[bulb];
        }
        for(int i=0;i<=100;i++){

            if(arr[i]){
                list.add(i);
            }
          
        }
          return list;
    }
}

// runtime - 3ms
class Solution {

    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] on = new boolean[101];
        List<Integer> ans = new ArrayList<>();
        for (int bulb : bulbs) {
            on[bulb] = !on[bulb];
        }
        for (int i = 1; i <= 100; ++i) {
            if (on[i]) {
                ans.add(i);
            }
        }
        return ans;
    }
}


class Solution 
{ 
	public java.util.List<Integer> toggleLightBulbs(java.util.List<Integer> bulbs) 
	{ 
		boolean[] on = new boolean[101]; 
		for (int b : bulbs) 
			on[b] = !on[b]; 
		java.util.List<Integer> ans = new java.util.ArrayList<>(); 
		for (int i = 1; i <= 100; i++) 
			if (on[i]) 
				ans.add(i); 
		return ans; 
	} 
}