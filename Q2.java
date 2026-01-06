//! Check if number is Positive, Negative or Zero
// public class Q2 {
//     public static void main(String[] args) {
//         int n=7;
//         if(n>0){
//             System.out.println("Positive");
//         }
//         else if (n<0){
//             System.out.println("Negetive");
//         }
//         else{
//             System.out.println("zero");
//         }
//     }
    
// }
//! Using ternary Operator
public class Q2{
    public static void main(String[] args) {
        int n =5;
        if (n==0){
            System.out.println("zero");
        }
        else{
            String result=n>0?"Positive":"negetive";
            System.out.println(result);
        }
    }
}

