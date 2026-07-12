package laboratori3.extra;

import java.util.Scanner;

//Joc d'endevinar una paraula, donant pistes del seu ordre alfabètic.
public class EndevinarParaula {

  //La paraula per endevinar és "objecte".
  public static final String PARAULA_SECRETA = "java";

  public static void main (String[] args) {
    Scanner lector = new Scanner(System.in);

    System.out.println("Comencem el joc.");
    System.out.println("Endevina el valor de la paraula del diccionari.");
    int intents = 0;

    boolean haEncertat = false;
    while (!haEncertat) {
      System.out.print("Quina paraula creus que és? ");
      String paraulaUsuari = lector.next();
      lector.nextLine();
      int posicio = paraulaUsuari.compareTo(PARAULA_SECRETA);
      if (posicio < 0) {
        //La paraula de l'usuari és anterior a la secreta.
        System.out.println("Has fallat! La paraula va després...");
      } else if  (posicio > 0) {
        //La paraula de l'usuari és posterior a la secreta
        System.out.println("Has fallat! La paraula va abans...");
      } else {
        //Si val 0, és que s'ha encertat.
        haEncertat = true;
      }
      intents++;
    }
    System.out.println("Enhorabona. Has encertat despres de " + intents + "intents!");
  }

}
