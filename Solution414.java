class Solution414 {
    public int thirdMax(int[] nums) {

    int primero=-1;
    int segundo=-1;
    int tercero=-1;

    for (int i=0;i<nums.length;i++){
        int num=nums[i];
        if (num == primero || num == segundo ||num == tercero) {
        continue; 
    } 
    if (num>primero){
        tercero=segundo;
        segundo=primero;
        primero=num;
    }else if (num>segundo){
        tercero=segundo;
        segundo=num;
    }else if (num>tercero){
        tercero=num;
    }
    }
    if (tercero==-1){
        return primero;
    }
    return tercero;
}
}