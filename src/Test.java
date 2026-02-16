public class Test {
    public static void main(String[] args) {

        int r = Lab09_7.sub(7,2);

        System.out.println("r = " + r);

        int a = Lab09_7.add(r, 4);

        System.out.println("a = " + a);

        int b = Lab09_7.max(3,8);

        System.out.println("b = " + b);

        int c = Lab09_7.max(a,r);

        System.out.println("c = " + c);

        int d = Lab09_7.min(7, Lab09_7.mul(4,2), Lab09_7.sub(9, 4));

        System.out.println("d = " + d);

    }

}

