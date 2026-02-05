
package Lec8_ObjectsAndClasses.MethodOverLoading.Number;


public class ChangingTheNumberOfParameter {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }
}
