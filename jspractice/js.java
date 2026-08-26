import java.util.*;

public class js {
    
    public static int factorial(int n){
        int fact = 1;
        for(int i=1; i<=n;i++){
            fact *= i;
        }
        return fact;
    }

    public static int bincoeff(int n, int r){
        int fact_n = factorial(n);
        int fact_r = factorial(r);
        int fact_nmr = factorial(n-r);

        return fact_n / (fact_r * fact_nmr); 
    }

    public static boolean primeOrNot(int n){

        // boolean isPrime = true;
        for(int i=2; i<n; i++){
            if(n % i == 0){
                return false;
            }
        }

       return true;
    }

    public static void primeRange(int n ){
        for(int i=2; i<=n; i++){
            if(primeOrNot(i)){
                System.out.println(i);
            }
        }
    }

    public static void binToDec(){
        int binNum = 11001;
        int dec = 0 ;
        int pow = 0;
        int num = binNum;
        while(binNum > 0){
            int lastDigit = binNum % 10;
            dec = dec + (lastDigit * (int)Math.pow(2 , pow));
            
            pow++;
            binNum = binNum/10;
        }
        System.out.println("the binary number of "+num+ " is " + dec);
    }

    public static void decToBin(int n){
        int pow = 0;
        int binNum = 0;
        int myNum = n;
        while(n > 0){
            int rem = n % 2;
            binNum = binNum + (rem * (int)Math.pow(10,pow));
            pow++;

            n = n/2;
        }
        System.out.println("binay form of "+myNum+ " = " +binNum);;
    }

    public static void hollowRectangle(){
        for(int i=1; i<=4; i++){
            for(int j=1 ; j<=5;j++){
                if(i==1 || i==4 || j==1 || j==5){
                    System.out.print(" *");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }   

    public static void invertedPyramid(){
        int n=4;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=i;j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    public static void invertedHalfPyramid(){
        for(int i=1; i<=5; i++){
            for(int j=1; j<=5-i+1; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    public static void floyDTriangle(){
        int n=5; 
        int counter = 1;
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print(counter);
                counter++;
            }
            System.out.println();
        }
    }
    
    public static void zeroAndOnes(int n){
         for(int i=1; i<=n;i++){
            for(int j=1; j<=i; j++){
                if((i+j)%2 == 0){
                    System.out.print(" 1");
                } else {
                    System.out.print(" 0");
                }
            }
            System.out.println();
         }
    }

    public static void butterflyPatten(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            for(int j=1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void solidRhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=n; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }

    public static void hollowRhombus(int n){
        for(int i=1; i<=n; i++){
            for(int j=1; j<=n-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=n; j++){
                if(i==1 || i==n || j==1 || j==n){
                    System.out.print(" *");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void diamondPattern(int n){
        int k=n+1;
        for(int i=1; i<=k; i++){
            for(int j=1; j<=k-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
        for(int i=n; i>=1; i--){
            for(int j=1; j<=k-i; j++){
                System.out.print("  ");
            }
            for(int j=1; j<=2*i-1; j++){
                System.out.print(" *");
            }
            System.out.println();
        }
    }
    public static void main (String[] args){
        
       
      diamondPattern(6);
        
    }
}