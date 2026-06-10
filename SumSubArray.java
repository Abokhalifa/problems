import java.util.ArrayList;

class SumSubarraySum {
    public static void main(String[] args){
        //int[] inputArray = {19,23,156,6,2,28,2};
        //int[] inputArray = {26,3,28,7};
        //int[] inputArray = {3,1,2};
        //int[] inputArray = {12,18,5,11,30,5};
        int[] inputArray = {12};
        ArrayList outputArrayList = new ArrayList<>();
        outputArrayList = subarraySum(inputArray, 59);
        for(int i =0; i < outputArrayList.size();i++){
            System.out.println(outputArrayList.get(i));
        }
    }




    static ArrayList<Integer> subarraySum(int[] arr, int target) {
        int leftPointer = 0;
        int rightPointer = 0;
        int localSum = arr[leftPointer]+arr[rightPointer];
        int arrLength = arr.length;
        ArrayList<Integer> outputArrayList = new ArrayList<>();
        
        
        while(rightPointer<arrLength){
            if(localSum>target){
                localSum-=arr[leftPointer];
                if(leftPointer<arrLength-1){
                    leftPointer++;
                }else break;
            }
            else if(localSum<target){
                if(rightPointer<arrLength-1){
                    rightPointer++;
                    localSum+=arr[rightPointer];
                }else break;
                
                
            }
            else{
                leftPointer+=1;
                rightPointer+=1;
                outputArrayList.add(leftPointer);
                outputArrayList.add(rightPointer);
                return outputArrayList;
            }
        }
        
        
            outputArrayList.add(-1);
            return outputArrayList;
    }
}