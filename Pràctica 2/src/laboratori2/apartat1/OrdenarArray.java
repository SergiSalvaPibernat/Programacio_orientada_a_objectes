package laboratori2.apartat1;

public class OrdenarArray {
  public static void main (String args[]) {
    //FER: codi que defineix i inicialitza l’array d’enters {7, 6, 8, 3, 2}

    //Apartat 1
    int arrayEnters[] = {7, 6, 8, 3, 2};

    //Apartat 2
    //int arrayEnters[] = {10, 3, 7, 6, 9, 8, 7, 1};

    //FER: Codi que visualitza per pantalla el contingut inicial de l’array sense ordenar
    System.out.print("{ ");
    for (int i = 0 ; i < arrayEnters.length - 1; i++) {
      System.out.print(arrayEnters[i] + ", ");
    }
    System.out.println(arrayEnters[arrayEnters.length - 1] + " }");

    //FER: Codi que implementa l’algorisme de la bombolla
    boolean swapped = true;
    while (swapped) {
      swapped = false;
      for (int i = 1; i < arrayEnters.length; i++) {
        if (arrayEnters[i - 1] > arrayEnters[i]) {
          int aux = arrayEnters[i - 1];
          arrayEnters[i - 1] = arrayEnters[i];
          arrayEnters[i] = aux;
          swapped = true;
        }
      }
    }

    //FER: Codi que visualitza per pantalla l’array final ordenat
    System.out.print("{ ");
    for (int i = 0 ; i < arrayEnters.length - 1; i++) {
      System.out.print(arrayEnters[i] + ", ");
    }
    System.out.println(arrayEnters[arrayEnters.length - 1] + " }");

  }
}
