// import java.util.Scanner;

// public class DSA {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);

//     }
// }

// // #1.1. Prime Number till n 
// import java.util.*; 
// public class DSA {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the range till we need to find Prime Number: ");
//         int n = sc.nextInt() ; 
//         System.out.print("The prime number in range "+ n +" : " );
//         printPrimeInRange(n);

//     }
//     public static boolean isPrime(int n){
//         if(n==2){
//             return true ; 
//         } else if(n<=1){
//             return false ; 
//         } else {
//             for(int i=2 ; i<=Math.sqrt(n) ; i++){
//                 if(n%i==0){
//                     return false ;
//                 }
//             }
//         }
//         return true ; 
//     }
//     public static void printPrimeInRange(int n){
//         for(int i=2 ; i<=n ; i++){
//             if(isPrime(i)){
//                 System.out.print(i + " ");
//             }
//         }
//     }

// }

// # 1.2 Binary number to Decimal number and vice versa :

// import java.util.Scanner;

// public class DSA {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter the Binary Number : ");
//         int bin = sc.nextInt(); 
//         System.out.print("Enter the Decimal Number : ");
//         int deci = sc.nextInt() ; 
//         binToDeci(bin);
//         deciToBin(deci);
//     }
//     public static void binToDeci(int bin){
//         int pow = 0 ; 
//         int deci = 0 ; 
//         int temp = bin ; 
//         while(bin>0){
//             int unit = bin%10 ; 
//             bin /= 10 ; 
//             deci = deci + unit * (int)Math.pow(2, pow) ; 
//             pow ++ ; 
//         }
//         System.out.println("The Decimal number of "+ temp + " is "+ deci);
//     }
//     public static void deciToBin(int deci){
//         // int pow = 0 ; 
//         StringBuilder binString = new StringBuilder(); 
//         // int bin = 0 ; 
//         int temp = deci ; 
//         while(deci>0){
//             int rem = deci % 2 ; 
//             deci /= 2 ; 
//             // bin = rem * (int)Math.pow(10, pow) + bin ; 
//             // pow ++ ; 

//             binString.insert(0, rem) ; 

//         }
//         // System.out.println("The Binary number of "+ temp + " is "+ bin);
//         System.out.println("The Binary number of "+ temp + " is "+ binString);
//     }
// }

// // # 1.3. Is palindrome or Not :

// import java.util.Scanner;

// public class DSA {
//     public static void main(String args[]) {
//         Scanner sc = new Scanner(System.in);
//         // System.out.print("Enter : ");
//         // String str = sc.next();
//         System.out.print("Enter number : ");
//         int n = sc.nextInt();

//     }

//     public static void isPalindromeStringBuilderMethod(String str) {
//         String rev = new StringBuilder(str).reverse().toString();
//         if (rev.equals(str)) {
//             System.out.println("The String is palindrome");
//             System.out.println("The palindrome value is : " + rev);
//         } else {
//             System.out.println("The String is not palindrome");
//             System.out.println("The palindrome value is : " + rev);
//         }
//     }

//     public static void isPalindromeIntegerMethod(int n) {
//         int rev = 0;
//         int Original = n;
//         while (Math.abs(n) > 0) {
//             int unit = n % 10;
//             n /= 10;
//             rev = rev * 10 + unit;
//         }
//         if (rev == Original) {
//             System.out.println("The number is palindrome");
//             System.out.println("The palindrome value is : " + rev);
//         } else {
//              System.out.println("The number is not palindrome");
//             System.out.println("The palindrome value is : " + rev);           
//         }

//     }

//     public static void isPalindromeStringMethod(int n) {
//         if (n < 0) {
//             String rev = new StringBuilder(String.valueOf(n).substring(1)).reverse().toString();
//             if (rev.equals(String.valueOf(n).substring(1))) {
//                 System.out.println("The number is palindrome");
//                 System.out.println("The palindrome value is : " + "-" + rev);
//             } else {
//                 System.out.println("The number is not palindrome");
//                 System.out.println("The palindrome value is : " + "-" + rev);
//             }

//         } else {
//             String rev = new StringBuilder(String.valueOf(n)).reverse().toString();
//             if (rev.equals(String.valueOf(n))) {
//                 System.out.println("The number is palindrome");
//                 System.out.println("The palindrome value is : " + rev);
//             } else {
//                 System.out.println("The number is not palindrome");
//                 System.out.println("The palindrome value is : " + rev);
//             }

//         }
//     }
// }

// # 1.4. Patterns : 

// # 1.4.1. Inverted star pattern :

// ****
// ***
// **
// * 

// # 1.4.2. Half pyramid pattern :

// 1
// 12
// 123
// 1234

// # 1.4.3. Character pattern : 

// A 
// BC 
// DEF 
// GHIJ

// # 1.4.4. Hollow rectangle pattern :

// *****
// *   *
// *   *
// *****

// # 1.4.5. Inverted & rotated half pyramid pattern :

//    *
//   **
//  ***
// ****

// # 1.4.6. Inverted half pyramid with number pattern :

// 12345
// 1234
// 123
// 12
// 1

// # 1.4.7. Floyd's triangle pattern :

// 1
// 2 3
// 4 5 6
// 7 8 9 10
// 11 12 13 14 15 

// # 1.4.8. 0-1(Binary) Triangle pattern :

// 1
// 01
// 101
// 0101
// 10101

// # 1.4.9. Butterfly pattern :

// *      *
// **    **
// ***  ***
// ********
// ********
// ***  ***
// **    **
// *      *

// # 1.4.10. Solid rhombus pattern :

//     *****
//    *****
//   ***** 
//  ***** 
// *****

// # 1.4.11. Hollow rhombus pattern :

//     *****
//    *   *
//   *   *
//  *   *
// *****

// # 1.4.12. Diamond pattern :

//    *
//   ***
//  *****
// *******
//  *****
//   ***
//    *

// # 1.4.13. Number pyramid pattern :

//     1 
//    2 2 
//   3 3 3 
//  4 4 4 4 
// 5 5 5 5 5

// # 1.4.14. Palindromic pattern with number pattern :

//     1
//    212
//   32123
//  4321234
// 543212345

import java.util.Scanner;

public class DSA {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of row : ");
        int n = sc.nextInt();
        // invertedStar(n);
        // halfPyramid(n);
        // characterPattern(n);
        // hollowRectangle(n);
        // invertedRotatedHalfPyramid(n);
        // invertedHalfPyramidWithNumber(n);
        // floydTriangle(n);
        // binaryTrianglePattern(n);
        // butterflyPattern(n);
        // solidRhombusPattern(n);
        // hollowRhombusPattern(n);
        // diamondPattern(n);
        // numberPyramidPattern(n);
        palindromicPatternWithNumberPattern(n);

    }

    public static void invertedStarPattern(int n) {
        for (int i = n; i > 0; i--) {
            for (int j = 0; j < i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void halfPyramidPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void characterPatternPattern(int n) {
        int tracker = 65;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((char) tracker);
                tracker++;
            }
            System.out.println();
        }
        System.out.println();

    }

    public static void hollowRectanglePattern(int n) {
        for (int i = 1; i <= n; i++) {
            if (i == 1 || i == n) {
                for (int j = 1; j <= n + 1; j++) {
                    System.out.print("*");
                }
            } else {
                for (int j = 1; j <= n + 1; j++) {
                    if (j == 1 || j == n + 1) {
                        System.out.print("*");
                    } else {
                        System.out.print(" ");
                    }
                }
            }
            System.out.println();
        }
    }

    public static void invertedRotatedHalfPyramidPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        System.out.println();
    }

    public static void invertedHalfPyramidWithNumberPattern(int n) {
        int tracker = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j <= n - i; j++) {
                System.out.print(tracker);
                tracker++;
            }
            tracker = 1;
            System.out.println();
        }
    }

    public static void floydTrianglePattern(int n) {
        int tracker = 1;
        for (int i = 0; i < n; i++) {
            for (int j = 1; j <= (2 * i + 1); j++) {
                if (j % 2 == 0) {
                    System.out.print(" ");

                } else {
                    System.out.print(tracker);
                    tracker++;
                }

            }
            System.out.println();
        }
    }

    public static void binaryTrianglePattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0) {
                    System.out.print("1");
                } else {
                    System.out.print("0");
                }
            }
            System.out.println();
        }

    }

    public static void butterflyPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

    }

    public static void solidRhombusPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void hollowRhombusPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= n; j++) {
                if (j == 1 || j == n || i == 1 || i == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }

    public static void diamondPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void numberPyramidPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            // Below for loop can avoid the last unwanted space.
            // for (int j = 1; j <= i; j++) {
            //     System.out.print(i);

            //     if (j < i) {
            //         System.out.print(" ");
            //     }
            // }
            System.out.println();
        }
        // // Alternate best method with time complexity O(n) using string method  :
        // for (int i = 1; i <= n; i++) {
        // System.out.print(" ".repeat(n - i));
        // System.out.println((i + " ").repeat(i).stripTrailing());
        // }

    }

    public static void palindromicPatternWithNumberPattern(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 0; j < i; j++) {
                System.out.print(i - j);
            }
            for (int j = 1; j < i; j++) {
                System.out.print(1 + j);
            }
            // We can use single for loop for palindromic pattern :
            // for (int j = 1; j <= 2 * i - 1; j++) {

            //     if (j <= i) {
            //         System.out.print(i - j + 1);
            //     } else {
            //         System.out.print(j - i + 1);
            //     }

            // }

            System.out.println();
        }
    }

}
