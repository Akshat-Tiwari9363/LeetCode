class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> b) {
        int o[]=new int[100];
        List<Integer> r=new ArrayList<Integer>();
        int i;
        for(i=0;i<b.size();i++){
            if(o[b.get(i)-1]==0){
                o[b.get(i)-1]=1;
            }else{
                o[b.get(i)-1]=0;
            }
        }
        for(i=0;i<o.length;i++){
            if(o[i]==1){
                r.add(i+1);
            }
        }
        return r;
    }
}