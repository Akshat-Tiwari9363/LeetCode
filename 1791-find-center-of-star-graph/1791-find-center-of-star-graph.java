class Solution {
    public int findCenter(int[][] e) {
        int i,j;
        for(i=1;i<=e.length+1;i++){
            for(j=0;j<e.length;j++){
                if(e[j][0]!=i && e[j][1]!=i){
                    break;
                }
            }
            if(j==e.length){
                return i;
            }
        }
        return -1;
    }
}