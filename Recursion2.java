// public class Recursion {
//     public static int sum(int k){
//         if(k>0){
//             return k + sum(k-1);//base case /stack over fllow

//         } else{
//             return 0;
//         }

//     }
//     public static void main(String[] args) {
//         int result = sum(6);
//         System.out.println("The total is "+ result);

        
//     }
    
// }
public class Recursion2 {
    public static int sum(int start , int end){
        if(end> start){
            return end + sum( start, end-1);
        } else{
            return end;
        }
    }
    public static void main(String[] args) {
        int result = sum(5, 10);
        System.out.println(result);
        
    }
}
//10 + 9 + 8 + 7 + 6 + 5