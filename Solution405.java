class Solution405 {
    public String toHex(int num) {
    
    if (num==0){
        return "0";
    }
    String hexadecimal="0123456789abcdef";
    StringBuilder resultado=new StringBuilder();
    while (num!=0){
        int residuo = num&15;
        char digito=hexadecimal.charAt(residuo);
        resultado.append(digito);
        num=num >>>4;
    }
    return resultado.reverse().toString();
    }
}