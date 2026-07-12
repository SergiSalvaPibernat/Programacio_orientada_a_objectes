package laboratori3.apartat3;

import java.util.Scanner;

public class TractarString {

  public static void main(String[] args) {

    Scanner lector = new Scanner(System.in);
    boolean executar = true;
    while (executar) {
      System.out.print("Comanda> ");
      String text = lector.nextLine();
      String[] comanda = text.split(" ");
      switch (comanda.length) {
        case 1:
          if ("fi".equalsIgnoreCase(comanda[0])) {
            executar = false;
          } else {
            System.out.println("Comanda incorrecta.");
          }
         break;
        case 2:
          if ("mida".equalsIgnoreCase(comanda[0])) {
            System.out.println("La mida es: " + comanda[1].length());
          } else if ("maj".equalsIgnoreCase(comanda[0])) {
            System.out.println("Resultat: " + comanda[1].toUpperCase());
          } else if ("min".equalsIgnoreCase(comanda[0])) {
            System.out.println("Resultat: " + comanda[1].toLowerCase());
          } else {
            System.out.println("Comanda incorrecta.");
          }
          break;
        case 3:
          if ("cmp".equalsIgnoreCase(comanda[0])) {
            if (comanda[1].compareTo(comanda[2]) > 0) {
              System.out.println("Resultat: <" + comanda[2] + "> es menor");
            } else if (comanda[1].compareTo(comanda[2]) < 0) {
              System.out.println("Resultat: <" + comanda[1] + "> es menor");
            } else {
              System.out.println("Resultat: Son iguals");
            }
          } else {
            System.out.println("Comanda incorrecta.");
          }
          break;
        default:
          System.out.println("Comanda incorrecta.");
      }
      System.out.println();
    }
    System.out.println("Programa finalitzat");
  }
}
