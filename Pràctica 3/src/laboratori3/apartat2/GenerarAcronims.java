package laboratori3.apartat2;

import java.util.Scanner;

public class GenerarAcronims {

  public static void main(String[] args) {
    //String text = "escola tècnica superior enginyeria telecomunicació barcelona";

    Scanner lector = new Scanner(System.in);
    String text = lector.nextLine();

    String acronim = "";

    //Dividim la frase en paraules, separades per espais.
    String[] paraules = text.split(" ");

    //Recorrem les paraules i escrivim cada inicial.
    for(int i = 0; i < paraules.length; i++) {
      acronim = acronim + paraules[i].charAt(0);
    }
    System.out.println(acronim.toUpperCase());
  }

}

