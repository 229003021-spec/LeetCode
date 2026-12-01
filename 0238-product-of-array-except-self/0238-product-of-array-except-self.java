class Solution {
    public int[] productExceptSelf(int[] nums) {
        //prefix product
        int right_pro,left_pro;
        left_pro=1;
        int len=nums.length;
        int[] ans = new int[len];
        for(int i=0;i<len;i++){
            ans[i] = left_pro;
            left_pro=left_pro*nums[i];
        }

        //right product
        right_pro=1;
        for(int i=len-1;i>=0;i--){
            ans[i]=ans[i]*right_pro;
            right_pro=right_pro*nums[i];
        }
        return ans;
    }
}