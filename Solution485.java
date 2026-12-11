class Solution485 {
    public int findMaxConsecutiveOnes(int[] nums) {

    int contador=0;
    int maximo=0;

    for(int i=0;i<nums.length;i++){
        if (nums[i]==1){
            contador ++;
        }else{
            contador=0;
        }
        if( contador>maximo){
            maximo=contador;
        }
    }
    return maximo;
    }
}