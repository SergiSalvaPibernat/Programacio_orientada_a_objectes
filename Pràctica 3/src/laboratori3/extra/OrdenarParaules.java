package laboratori3.extra;

import java.util.Scanner;

public class OrdenarParaules {

  public static void main (String[] args) {
    Scanner lector = new Scanner(System.in);

    System.out.println("Escriu una frase:");
    String text = lector.nextLine();

    String[] paraules = text.split(" ");

    boolean swapped = true;
    while (swapped) {
      swapped = false;
      for (int i = 1; i < paraules.length; i++) {
        if (0 < paraules[i - 1].compareToIgnoreCase(paraules[i])) {
          String aux = paraules[i - 1];
          paraules[i - 1] = paraules[i];
          paraules[i] = aux;
          swapped = true;
        }
      }
    }

    for (int i = 0 ; i < paraules.length - 1; i++) {
      System.out.print(paraules[i] + " ");
    }
    System.out.println(paraules[paraules.length - 1]);


  }

}
