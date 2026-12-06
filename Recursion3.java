public class Recursion3 {
    public static int methode(int x ,int y){
        if(x>y){
            return x =x * y-1;
        }else{
            return 0;
        }
    }
    public static void main(String[] args) {
        int result = methode(10, 1);
        System.out.println(result);
        
    }
}
// for(int i =10; i>=0; i--)
