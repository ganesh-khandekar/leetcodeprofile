class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] num = new int[nums.length];
       int i=0,j=0,k=0;
       boolean flag=true;
       while(i<nums.length && j<nums.length){
        while(i<nums.length&&nums[i]<0){
            i++;
        }
        while(j<nums.length&&nums[j]>=0){
            j++;
        }
        if(i<nums.length&&k<nums.length&&flag){
            num[k]=nums[i];
            i++;
                    k++;

            flag=false;
        }else if(i<nums.length&&k<nums.length&&!flag){
            num[k]=nums[j];
            j++;
                    k++;

            flag=true;
        }
       }
       if(i<num.length){
        num[k]=nums[i];

       }else{
        num[k]=nums[j];
       }
       return num;
    }
}