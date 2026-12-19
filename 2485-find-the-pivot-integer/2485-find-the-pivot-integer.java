class Solution {
    public int pivotInteger(int n) {
        int sum=0;
        for(int i=0;i<=n;i++){
            sum+=i;
        }
        int from_last=n;
        while(from_last!=sum){
            sum-=n;
            from_last+=n-1;
            n=n-1;
            if(n<=0)
                return -1;
        }
        return n;
    }
}