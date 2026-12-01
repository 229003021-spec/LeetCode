class Solution {
    public int[] productExceptSelf(int[] nums) {
        //prefix product

        int left_pro=1;
        int[] ans = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            ans[i] = left_pro;
            left_pro*=nums[i];
        }

        //right product
        int right_pro=1;
        for(int i=nums.length-1;i>=0;i--){
            ans[i]*=right_pro;
            right_pro*=nums[i];
        }
        return ans;
    }
}