class Solution {
    public int findContentChildren(int[] g, int[] s) {

        Arrays.sort(s);
        Arrays.sort(g);

        int x=0,y=0;

        while(x<s.length && y<g.length){

            if(s[x]>=g[y]){
                y++;
                x++;
            }
            else{
                x++;
            }

        }

      return y;
       }
    }