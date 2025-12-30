public class SumThree {
    // This program computes and presents the sum of three integers.
    public static void main(String[] args) {
        System.out.println(
                args[0] + " + " + args[1] + " + " + args[2] + " = " +
                        (Integer.parseInt(args[0])
                                + Integer.parseInt(
                                args[1]) + Integer.parseInt(args[2])));

    }
}
