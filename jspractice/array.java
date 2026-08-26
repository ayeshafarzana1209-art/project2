import java.lang.classfile.constantpool.IntegerEntry;
import java.util.*;
import java.util.Collections;

public class array {
    public static void arrys(int marks[]){
        for(int i=0; i<marks.length; i++){
            marks[i] = marks[i] + 1;
            System.out.println(marks[i]);
        }
        
    }


    public static void findLargest(int arr[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        System.out.println("largest: " +largest);
        System.out.println("smallest: " +smallest);
    }

    public static int binarySearch(int arr[], int key){
        int start = 0;
        int end = arr.length-1;

        while(start <= end){
            int mid = (start + end) / 2;

            if(arr[mid] == key){
                return mid;
            }
            if(arr[mid] < key){
                start = mid+1;
            } else {
                end = mid-1;
            } 
        }
        return -1;
    }

    

    public static void revArray(int arr[]){
        int first = 0, last = arr.length-1;
        
        while(first < last){
            int temp = arr[last];
            arr[last] = arr[first];
            arr[first] = temp;
            first++;
            last--;
        }
        
    }

    public static void pairs(int arr[]){
        int tp = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                System.out.print("(" + arr[i] + "," + arr[j]+ ")");
                tp++;
            }
            System.out.println();
        }
        System.out.println("total pairs: " +tp);
    }

    public static void subArrays(int arr[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                int sum = 0;
                for(int k=i; k<=j; k++){
                    sum = sum + arr[k];
                    System.out.print(arr[k]+" " );
                }
                System.out.print("=> " +sum);
                System.out.println();
                
                if(largest < sum){
                    largest = sum;
                }
                if(smallest > sum){
                    smallest = sum;
                }
            }
            System.out.println();
        }
        System.out.println("largest of all subarray is: "+largest);
        System.out.println("smallest of all subarray is: "+smallest);
    }

    public static void maxSubArrayWithPrefix(int arr[]){
        int sum = 0;
        int maxSum = Integer.MIN_VALUE;
        int prefix[] = new int[arr.length];

        prefix[0] = arr[0];
        for(int i=1; i<prefix.length; i++){
            prefix[i] = prefix[i-1] + arr[i];
        }

        for(int i=0; i<arr.length; i++){
            for(int j=i; j<arr.length; j++){
                sum = i == 0 ? prefix[j] : prefix[j] - prefix[i-1];
                
                if(maxSum < sum){
                    maxSum = sum;
                }
            }
        }
        System.out.print("max sum = " +maxSum);
    }

    public static void kadens(int arr[]){
        int maxSum = arr[0];
        int sum = 0;
        
        for(int i=1; i<arr.length; i++){
                sum = sum + arr[i];
                if(sum < 0){
                    sum = 0;
                }
                maxSum = Math.max(sum, maxSum);
        }

        
        // only for all nefative array!!!
        // for(int i=1; i<arr.length; i++){
        //     if(arr[i] > maxSum){
        //         maxSum = arr[i];
        //     }
        // }


        System.out.println("our max subarray sum is: "+maxSum);
    }

    public static void trappingRainWater(int height[]){
        //calculate left max boundary
        int leftMax[] = new int[height.length];
        leftMax[0] = height[0];
        for(int i=1; i<height.length; i++){
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }
        //calculate right max boundary
        int rightMax[] = new int[height.length];
        rightMax[height.length-1] = height[height.length-1];
        for(int i=height.length-2; i>=0; i--){
            rightMax[i] = Math.max(height[i], rightMax[i+1]);
        }
        //loop

        int trappedWater= 0;
        for(int i=0 ; i<height.length; i++){
            //waterlevel
            int waterLevel = Math.min(leftMax[i], rightMax[i]);
            //trapped water
            trappedWater += (waterLevel - height[i]);
        }
        System.out.println(trappedWater);
    }

    public static int buyAndSellStocks(int prices[]){
        int buyPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for(int i=0; i<prices.length; i++){
            if(buyPrice < prices[i]){
                int profit = prices[i] - buyPrice;
                maxProfit = Math.max(profit, maxProfit);
            } else {
                buyPrice = prices[i];
            }
        }
        return maxProfit;
    }

    public static boolean repeatedNumber(int arr[]){
        for(int i=0; i<arr.length; i++){
            for(int j=i+1; j<arr.length; j++){
                if(arr[i] == arr[j]){
                    return true;
                } 
            }
        }
         return false;
    }

    public static void findIndexElement(int arr[], int found){
        int start = 0, end = arr.length-1;
        for(int i=0; i<arr.length; i++){
            int mid = (start + end) / 2;
            if(arr[mid] == found){
                System.out.println(i);
            }
            if(arr[mid] < found){
                start = mid+1;
            }
            if(arr[mid] > found){
                end = mid - 1;
            }
        }
         System.out.println();

    }

    public static void bubbleSort(int arr[]){
        for(int i=0; i<arr.length-1; i++){
            for(int j=0; j<arr.length-1-i; j++){
                if(arr[j] > arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void selectioSort(int arr[]){
        for(int i=0;i<arr.length-1;i++){
            int minPos= i;
            for(int j=i+1; j<arr.length;j++){
                if(arr[minPos] > arr[j]){
                    minPos = j; 
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
        }


        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void insertioSort(int arr[]){
        for(int i=1; i<arr.length; i++){
            int curr = arr[i];
            int prev = i-1;
            while(prev >= 0 && arr[prev]> curr){
                arr[prev + 1] = arr[prev];
                prev--;
            }
            arr[prev + 1] = curr;
        }
        for(int i=0; i<arr.length; i++){
            System.out.print(arr[i] + " ");
        }
    }

    // public static void inbuildSort(int arr[]){
    //     Arrays.sort(arr, Collections.reverseOrder());

    //     for(int i=0; i<arr.length; i++){
    //         System.out.print(arr[i] + " ");
    //     }
    // }

    public static void countingSort(int arr[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<arr.length; i++){
            largest = Math.max(largest, arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0; i<arr.length; i++){
            count[arr[i]]++;
        }

        int j=0;
        for(int i=0; i<count.length; i++){
            while(count[i] > 0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void spiralMatrix(int matrix[][]){
        int startCol = 0;
        int startRow = 0;
        int endCol = matrix.length-1;
        int endRow = matrix.length-1;

        while(startCol <= endCol && startRow <= endRow){
            //top
            for(int j=startCol; j<=endCol; j++){
                System.out.print(matrix[startRow][j] + " ");
            }

            //right
            for(int i=startRow+1;i<=endRow; i++ ){
                System.out.print(matrix[i][endCol] + " ");
            }

            //bottom
            for(int j=endCol-1; j>=startCol; j-- ){
                System.out.print(matrix[endRow][j] +  " ");
            }

            //left
            for(int i=endRow-1; i>=startRow+1; i--){
                System.out.print(matrix[i][startCol] +  " ");
            }
            startCol++;
            endCol--;
            startRow++;
            endRow--;
        }
        System.out.println();
    }

    public static int diagonalMatrixSum(int matrix[][]){
        int sum = 0;
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix.length; j++){
                if(i == j){
                    sum += matrix[i][j];
                }
                else if((i+j) == matrix.length-1){
                    sum += matrix[i][j];
                }
            }
        }
        return sum;
    }

    public static boolean searchInSortMatrix(int matrix[][], int key){
        int row = 0, col = matrix[0].length-1;
        while(row < matrix.length && col >= 0){
            if(matrix[row][col] == key){
                System.out.print("found at (" +row+ "," +col+ ")"); 
                return true;
            }
            else if(key < matrix[row][col]){
                col--;
            } 
            else {
                row++;
            }
        }
        System.out.print("key not found");
        return false;
    }

    public static void printNoSeven(int arr[][], int num){
        int count = 0;
        for(int i=0; i<arr.length; i++){
            for(int j=0; j<arr[i].length; j++){
                if(arr[i][j] == num){
                    count++;
                }
            }
        }
        System.out.print(count);
    }

    public static void printRowTwo(int nums[][]){
        int sum = 0;
        
            for(int j=0; j<nums[0].length; j++){
                sum += nums[1][j];
            }
        
        System.out.print(sum);
    }

    public static void transpose(){
        int row =2,  col = 3;
        
        int[][] arr = {{4,7,8},{8,8,7}};
        printMatrix(arr);

        int[][] transpose = new int[col][row];

        for(int i=0; i<row; i++){
            for(int j=0; j<col; j++){
                transpose[j][i] = arr[i][j];
            }
        }
        printMatrix(transpose);
    }

    public static void printMatrix(int[][] matrix){
        for(int i=0; i<matrix.length; i++){
            for(int j=0; j<matrix[0].length; j++){
                
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static boolean stringPalindrome(String str){
        for(int i=0; i<str.length()/2; i++){
            if(str.charAt(i) != str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    public static float routrShortestPath(String path){
        int x =0, y=0;
        for(int i=0; i<path.length(); i++){
            char dir = path.charAt(i);
            if(dir == 'N'){y++;}
            else if(dir == 'S'){ y-- ;}
            else if(dir == 'E'){x++; }
            else {x--;}
        }
        int X2 = x*x;
        int Y2 = y*y;
        return (float)Math.sqrt(X2 + Y2);
        
    }

    public static String pritLargestString(){
        String fruits[] = {"apple","banana","mango"};

        String largest = fruits[0];
        for(int i=0; i<fruits.length; i++){
            if(largest.compareTo(fruits[i]) < 0){
                largest = fruits[i];
            }
        }
        return largest;
    }

    public static String firstCharToUpperCase(String str){
        StringBuilder sb = new StringBuilder("");

        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);

        for(int i=1; i<str.length(); i++){
            if(str.charAt(i) == ' ' && i<str.length()-1){
                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            } else {

                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static String compress(String str){
        String newStr = "";

        for(int i=0; i<str.length(); i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            newStr += str.charAt(i);
            if(count>1){
                newStr += count.toString();
            }
        }
        return newStr;
    }

    public static void main(String args[]){
        String str = "aaabbccc";
        // System.out.print(stringPalindrome(str));

        System.out.print(compress(str));
        
        
        
       
       
        
        
       
 
        // for(int i=0; i<arr.length; i++){
        //     System.out.print(arr[i] + " ");
        // }
        // System.out.println();
        
    }
}
