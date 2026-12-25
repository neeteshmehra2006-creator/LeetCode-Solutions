class Solution {

    public boolean isPrefix(String ch,String s){

        if(ch.length() > s.length())return false;
        
        for(int i = 0; i<ch.length(); i++){
            if(ch.charAt(i) != s.charAt(i)){
                return false;
            }
        }
        return true;
    }

    public int countPrefixes(String[] words, String s) {
       int count = 0; 
       for(int i = 0; i<words.length; i++){
         String ch = words[i];
         if(isPrefix(ch,s)){
            count++;
         }
       } 
       return count;
    }
}