package laboratori3.apartat1;

import java.util.Scanner;

public class InverteixCadena {

  public static void main (String[] args) {
    //String text = "Escola Tècnica Superior Enginyeria Telecomunicació Barcelona";

    Scanner lector = new Scanner(System.in);
    String text = lector.nextLine();

    text = text.toLowerCase();
    text = text.trim();

    //Es recorren les posicions de la cadena de text una per una.
    for (int i = text.length() - 1; i >= 0; i--) {
      System.out.print(text.charAt(i));
    }
    System.out.println();
  }
}

