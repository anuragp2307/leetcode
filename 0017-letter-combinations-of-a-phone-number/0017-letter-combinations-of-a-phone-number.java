class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans=new ArrayList<>();
        if(digits.length()==0){
            return ans;
        }
        String[] keys={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
        ans.add("");
        for(int i=0;i<digits.length();i++){
            String letters=keys[digits.charAt(i)-'0'];
            List<String>next= new ArrayList<>();
            for(String prefix:ans){


            
                for(int j=0;j<letters.length();j++){
                next.add(prefix+letters.charAt(j));
            }
        }
        ans=next;
        }
    
        return ans;

        
    }
   
}