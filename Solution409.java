class Solution409 {
    public int longestPalindrome(String s) {
    
    int [] frecuencia = new int[128];

    for (int i=0; i<s.length();i++){
        frecuencia[s.charAt(i)]++;
    }
    int longitud=0;
    boolean impar=false;

    for (int j=0;j<frecuencia.length;j++){
        longitud+=(frecuencia[j]/2)*2;

        if (frecuencia[j]%2==1){
        impar=true;
        }
    }
    if (impar){
    longitud++;
    }
    return longitud;
    }
}