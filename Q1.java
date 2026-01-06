//! check whether a number is even or odd or zero

public class Q1 {
    public static void main(String[] args) {
        int n=6;
        if(n==0){
            System.out.println("ZERO");
        }
        else if(n%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }
    
}

//! using ternary operator
// class Q1Ternary {
//     public static void main(String[] args) {
//         int n=0;
//         String result = (n == 0) ? "ZERO" : (n % 2 == 0) ? "Even" : "Odd";
//         System.out.println(result);
//     }
// }

//! Without using % operator
// public class InnerQ1 {
//     public static void main(String[] args) {
//         int n=5;
//         if(n/2*2==n){
//             if(n==0){
//                 System.out.println("ZERO");
//             }
//             else{
//                 System.out.println("Even");
//             }
//         }
//         else{
//             System.out.println("Odd");
//         }
//     }
// }

//! Using switch case
// class Q1Switch {
//     public static void main(String[] args) {
//         int n = 0;

//         switch (n % 2) {
//             case 0:
//                 System.out.println("Even");
//                 break;
//             case 1:
//                 System.out.println("Odd");
//                 break;
//         }
//     }
// }

//! Using bitwise operator
// class Q1Bitwise {
//     public static void main(String[] args) {
//         int n=4;
//         if(n==0){
//             System.out.println("ZERO");
//         }
//         else if((n & 1) == 0){
//             System.out.println("Even");
//         }
//         else{
//             System.out.println("Odd");
//         }
//     }
// }
