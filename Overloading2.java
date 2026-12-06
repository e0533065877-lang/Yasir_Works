public class Overloading2 {
    static int pluseMethod(int x , int y){
        return x+y;
    }
    static double pluseMethodo(double x, double y){
        return x+y;
    }
    public static void main(String[] args) {
        int num1 = pluseMethod(5, 6);
        double num2 = pluseMethodo(4.6, 5.7);
        System.out.println(num1);
        System.out.println(num2);
        
    }
}
