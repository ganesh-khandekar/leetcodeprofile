class Solution {
    public int majorityElement(int[] nums) {
          if(nums.length==1){
            return nums[0];
        }
        HashMap<Integer,Integer>map =new HashMap<>();
        int max=1,val=nums[0];
        map.put(nums[0],1);
        for(int i=1;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
                if(max<map.get(nums[i])){
                     max=max+1;
                      val=nums[i];
                }
            }else if(!map.containsKey(nums[i])){
                map.put(nums[i],1);
                  
            }
        }
        return val;
    }
}