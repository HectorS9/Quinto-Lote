class Solution1480 {
    public int[] runningSum(int[] nums) {

    int [] resultado = new int [nums.length];
    int suma=0;

    for (int i=0;i<nums.length;i++){
        suma+=nums[i];
        resultado[i]=suma;
    }
    return resultado;
    }
}