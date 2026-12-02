class Solution {
    public int climbStairs(int n) {
        // if(n==1){
        //     return 1;}
        // else if(n==2){
        //     return 2;}
        // else if(n>=3){
        //     return climbStairs(n-1)+climbStairs(n-2);}
        
        if(n<=2 && n>0)
            return n;

        int step_prev = 2;
        int step_prev_prev =1;
        for(int i=3;i<=n;i++){
            int current = step_prev+step_prev_prev;
            step_prev_prev=step_prev;
            step_prev=current;
        }
        return step_prev;
        
    }
}