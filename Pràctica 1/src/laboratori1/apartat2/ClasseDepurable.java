package laboratori1.apartat2;


public class ClasseDepurable {
    public static void main (String args[]) {
        int a = 0;
        int b = 3;
        int res = 0;

        res = a + b;
        a = 5;
        b = a * b;
        res = res + b;

        System.out.println("El resultat és " + res + ".");
    }
}
