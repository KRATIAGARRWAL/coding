class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n=words.length;
        int prev=0;
        for(int i=0;i<n;i++){
            int l= words[i].length();
            if(prev==s.length()) return true;
            if(prev+l>s.length())return false;
            String k= s.substring(prev,prev+l);
            // System.out.println(k);
            if(k.equals("")) return true;
            prev=prev+l;
            
            if(k.equals(words[i])) continue;
            return false;
        }
        if(prev!=s.length()) return false;
        return true;
    }
}