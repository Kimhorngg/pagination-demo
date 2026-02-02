public class arrayReviewing {
    public static void main(String[] args) {
//        To insert element into array at specific position (index)

        int []arr={4,6,9,2,5};
        int [] newArr = new int [arr.length+1];
        int j = 0;

//        for(int i = 0 ; i < newArr.length ; i++){
//            if(i == 2){
//                newArr[i]=2;
//            }
//            else{
//               newArr[i]= arr[j++];
//            }
//            System.out.println(newArr[i]);
//        }
//       to delete element into array

        int[] deleteArr = new int[arr.length - 1];


        for(int i = 0; i < arr.length; i++){
            if(arr[i] != 9){
                deleteArr[j++] = arr[i];
            }
        }

        for(int a: deleteArr){
            System.out.print(a + " ");
        }






    }

}
