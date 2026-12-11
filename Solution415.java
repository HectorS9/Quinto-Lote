class Solution415 {
    public String addStrings(String num1, String num2) {

    int i= num1.length()-1;
    int j=num2.length()-1;
    int acarreo=0;
    String resultado ="";

    while (i>=0 || j>=0){
        int digito1=0;
        int digito2=0;

        if (i>=0){
            digito1=num1.charAt(i)-'0';
        }
        if (j>=0){
            digito2=num2.charAt(j)-'0';
        }
        int suma=digito1+digito2+acarreo;
         int digito=suma%10;
         acarreo=suma/10;
         resultado=digito+resultado;

         i--;
         j--;
    }   
    if (acarreo !=0){
        resultado=acarreo+resultado;
    }
    return resultado;
    }
}