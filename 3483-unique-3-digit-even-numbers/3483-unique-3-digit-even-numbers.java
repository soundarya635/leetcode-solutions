class Solution {
    public int totalNumbers(int[] d) {
        HashSet<Integer> l=new HashSet<>();
        int n=d.length;
        for(int i=0;i<n;i++){
            if(d[i]==0) continue;
            for(int j=0;j<n;j++){
                if( i==j) continue;
                for(int k=0;k<n;k++){
                    if(k==i || k==j) continue;
                    if(d[k]%2==0){
                        int num=d[i]*100 + d[j]*10 + d[k];
                        l.add(num);
                        
                    }
                }
            }
        }
       
        return l.size();
    }
}