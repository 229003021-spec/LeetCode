class Solution {
    public int[] productExceptSelf(int[] nums) {
        //prefix product

        int left_pro=1;
        int len=nums.length;
        int[] ans = new int[len];
        for(int i=0;i<len;){
            ans[i] = left_pro;
            left_pro=left_pro*nums[i];
            i++;
        }

        //right product
        int right_pro=1;
        for(int i=len-1;i>=0;){
            ans[i]=ans[i]*right_pro;
            right_pro=right_pro*nums[i];
            i--;
        }
        return ans;
    }
}