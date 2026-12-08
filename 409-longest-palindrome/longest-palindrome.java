class Solution {
    public int longestPalindrome(String s) {
        int freq []=new int [128];
        int count=0;
        //Using Frequnecy Array
        for(int i=0;i<s.length();i++){
            freq[s.charAt(i)]++;
        }
        boolean odd=false;
        for(int i = 0;i<128;i++){
            count+=(freq[i]/2)*2;
            if(freq[i]%2==1){
                odd=true;
            }
            }
            if(odd){
                count++;
            }
            return count;
        }
    }
