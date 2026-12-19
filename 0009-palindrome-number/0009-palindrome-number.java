class Solution {
    public boolean isPalindrome(int x) {
        if(x<0){
            return false;
        }
        int temp=x;
        int count=0;
        while(temp!=0){
            count++;
            temp=(int)temp/10;
        }
        temp=x;
        int[] arr=new int[count];
        for(int i=0;i<count;i++){
            int tem =(int) temp%10;
            arr[i]=tem;
            temp =  (int)temp/10;
        } 
        int[] temp_arr = new int[count];
        for(int i=0;i<count;i++){
            temp_arr[count-i-1] = arr[i];
        }
        for(int i=0;i<count;i++){
            if(arr[i]!=temp_arr[i])
                return false;
        }
        return true;

    }
}