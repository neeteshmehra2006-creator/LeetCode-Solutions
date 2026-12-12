class Solution {
    public String defangIPaddr(String address) {
      String res = "";
      Queue<Character>q = new LinkedList<>();

      for(int i = 0; i<address.length(); i++){
         q.offer(address.charAt(i));
      } 
      while(q.size() != 0){
         if(q.peek() != '.'){
            res = res + q.poll();
         }
         else{
            res = res + '['+q.poll()+']';
         }
      } 
      return res;
    }
}