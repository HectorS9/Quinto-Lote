class Solution389 {
    public char findTheDifference(String s, String t) {
        
        int resultado =0;

        for (int i=0; i<s.length();i++){
            resultado  ^=s.charAt(i);
        }
        for (int i=0;i<t.length();i++){
            resultado ^=t.charAt(i);
        }
        return (char) resultado;
    }
}