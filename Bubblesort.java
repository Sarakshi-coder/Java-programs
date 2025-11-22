public class Bubblesort
{
    public static void main(String[] args){
        int nums[]={2,-1,3,5,0,4};
        int n=nums.length;
        for(int i=0;i<n-1;i++){
            for(int j=0;j<n-i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        System.out.println("Sorted array:");
        for(int i=0;i<n;i++){
            System.out.print(nums[i]+" ");
        }
    }

}