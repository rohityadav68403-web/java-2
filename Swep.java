public class Swep {
    static void main() {
        int a = 10;
        int b = 11;
        a = b;
        int c = a;
        b = c;
        System.out.println("A="+a);
        System.out.println("B="+c);
    }
}