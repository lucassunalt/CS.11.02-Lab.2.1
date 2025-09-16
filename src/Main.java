/**
*****************************************************************************************************
* By writing your name in the space provided below, you are honouring the CIS academic honesty pledge 
* “I have neither given nor received unauthorized aid on this piece of work.”
* NAME: 
*****************************************************************************************************
*/

public class Main {
    public static void main(String[] args) {
        int sum1 = add(3, 8);
        System.out.println(sum1);

        int sum2 = add(3, 8, 4, 9);
        System.out.println(sum2);

        String morning = morningGreeting("Toby Fox");
        System.out.println(morning);

        String afternoon = afternoonGreeting("Mac Miller");
        System.out.println(afternoon);

        String tripled = triple("oohbaby");
        System.out.println(tripled);

        double half1 = half(8);
        System.out.println(half1);

        double half2 = half(17);
        System.out.println(half2);

        int round1 = roundPositiveValueToNearestInteger(8.5);
        System.out.println(round1);

        int round2 = roundPositiveValueToNearestInteger(8.49);
        System.out.println(round2);

        int round3 = roundNegativeValueToNearestInteger(-8.5);
        System.out.println(round3);

        int round4 = roundNegativeValueToNearestInteger(-8.49);
        System.out.println(round4);
    }

    // 1. add
    public static int add(int a, int b) {
        return a + b;
    }
    
    // 2. add
    public static int add(int a, int b, int c, int d) {
        return add(add(a, b), add(c, d));
    }

    // 3. morningGreeting
    public static String morningGreeting(String name) {
        return "早上好, " + name + "!";
    }

    // 4. afternoonGreeting
    public static String afternoonGreeting(String name) {
        return "下午好, " + name + "!";
    }

    // 5. triple
    public static String triple(String str) {
        return str + str + str;
    }
    // 6. half
    public static double half(int a) {
        return a / 2.0;
    }
    // 7. roundPositiveValueToNearestInteger
    public static int roundPositiveValueToNearestInteger(double a) {
        return (int) (a + 0.5);
    }
    // 8. roundNegativeValueToNearestInteger
    public static int roundNegativeValueToNearestInteger(double a) {
        return (int) (a - 0.5);
    }
}
