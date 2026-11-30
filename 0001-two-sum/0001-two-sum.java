class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] res = new int[2];
        int a= nums.length;
        if(target>=0){
        for(int i=0;i<a;i++){
            if(nums[i]>target){
                continue;
            }
            else if(nums[i]==target){
                res[0]=i;
                boolean found = false;
                for(int j=0;j<a;j++){
                      if(res[0]==j){
                        continue;
                    }
                    if(nums[j]==0){
                        res[1]=j;
                        found =true;
                        break;
                    }
                }
                if (found){
                    break;
                }
                continue;
            }
            else if(nums[i]<target){
                res[0]=i;
                boolean found =false;
                int needed = target-nums[i];
                for(int j=0;j<a;j++){
                    if(res[0]==j){
                        continue;
                    }
                    if(nums[j]==needed){
                        res[1]=j;
                        found = true;
                        break;
                    }
                }
                if(found){
                    break;
                }
                continue;
            }
        }}

        if (target<0){
             for(int i=0;i<a;i++){ 
              res[0]=i;
                boolean found =false;
                int needed = target-nums[i];
                for(int j=0;j<a;j++){
                    if(res[0]==j){
                        continue;
                    }
                    if(nums[j]==needed){
                        res[1]=j;
                        found = true;
                        break;
                    }
                }
                if(found){
                    break;
                }
                continue;
            }}
        return res;
    }
}