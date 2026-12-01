class Solution {
    public int maxSubArray(int[] nums) {
        // int max=0;
        // int len=nums.length;
        // for(int i=0;i<len;i++){
        //     max+=nums[i];
        // }
        
        // for(int i=0;i<len;i++){
        //     int sum=0;
        //     for(int j=i;j<len;j++){
        //         sum+=nums[j];
        //         if(sum>=0){
        //         if(sum>max){
        //             max=sum;
        //         }
        //     }
        //         else if(sum<0 && max<0){
        //             if(sum>max){
        //                 max=sum;
        //             }
        //         }
        //     }
        // }
        // return max;


        // Kadane's algo
        int current_max = nums[0];
        int global_max = nums[0];
        for(int i=1;i<nums.length;i++){
            current_max = Math.max(nums[i],nums[i]+current_max);
            global_max = Math.max(current_max,global_max);
        }
        return global_max;



    }
}