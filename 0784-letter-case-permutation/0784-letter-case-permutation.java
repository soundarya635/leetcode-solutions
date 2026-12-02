class Solution {
    List<String> l=new ArrayList<>();
    public List<String> letterCasePermutation(String s) {
        recur(s,0,"");
        return l;
    }
    public void recur(String s,int i,String res){
        if(i==s.length()) {
            l.add(res);
            return;
        }
        if(Character.isDigit(s.charAt(i))) recur(s,i+1,res+s.charAt(i));
        else{
            recur(s,i+1,res+Character.toLowerCase(s.charAt(i)));
            recur(s,i+1,res+Character.toUpperCase(s.charAt(i)));
        }
        
    }
}

   