// class Solution {
//     public void sortColors(int[] nums) {
//         int z=0;
//         int o=0;
//         int t=0;

//         for(int num:nums){
//             if(num==0)z++;
//             else if(num==1)o++;
//             else{
//                 t++;
//             }
//         }
// int k=0;
//         for(int i=0;i<z;i++){
//             nums[k]=0;
//             k++;
//         }
//         for(int i=0;i<o;i++){
//             nums[k]=1;
//             k++;
//         }
//         for(int i=0;i<t;i++){
//             nums[k]=2;
//             k++;
//         }

//     }
// }










class Solution {
    public void sortColors(int[] nums) {
    int z=0;
    int o=0;
    int t=0;

    for(int num:nums){
        if(num==0){
            z++;
        }
        else if(num==1){
            o++;
        }
        else{
           t++;
        }
        
    }

   

    int k=0;
    for(int i=0;i<z;i++){
      nums[k]=0;
        k++;
    }
    for(int i=z;i<z+o;i++){
        nums[k]=1;
        k++;
    }
    for(int i=z+o;i<z+o+t;i++){
       nums[k]=2;
        k++;
    }

   

    }
}