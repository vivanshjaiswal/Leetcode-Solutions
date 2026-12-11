class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int Sum=0;
        for(int i=0;i<arr.length;i++){
            Sum+=arr[i];
        }
        int sum=0;
        int count=0;
        if(Sum%3!=0) return false;
        int target=Sum/3;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(sum==target){
                count++;
                sum=0;
                if(count==2 && i<arr.length-1) return true;              
            }
        }
        return false;
    }
}