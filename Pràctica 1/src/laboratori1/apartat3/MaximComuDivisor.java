package laboratori1.apartat3;


public class MaximComuDivisor {
    public static void main (String args[]) {
        int a = 443;
        int b = 701;
        int res = 0;
        //FER codi de l’algorisme d’Euclides per al càlcul de màxim comú divisor.
        if (b > a) {
          int t = b;
          b = a;
          a = t;
        }
        while (b != 0) {
          int r = a%b;
          a = b;
          b = r;
        }
        res = a;
        //El resultat ha d'estar a la variable "res". Mostrar-lo per pantalla.
        System.out.println("El resultat és " + res  + ".");
    }    
}
