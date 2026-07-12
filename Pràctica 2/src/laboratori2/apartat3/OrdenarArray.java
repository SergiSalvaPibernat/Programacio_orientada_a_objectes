package laboratori2.apartat3;

public class OrdenarArray {
  public static void main (String args[]) {
    //FER: codi que defineix i inicialitza l’array d’enters {7, 6, 8, 3, 2}

    //Apartat 1
    //int arrayEnters[] = {7, 6, 8, 3, 2};

    //Apartat 2
    //int arrayEnters[] = {10, 3, 7, 6, 9, 8, 7, 1};

    //Apartat 3
    int arrayEnters[] = new int[10];
    for (int i = 0; i < arrayEnters.length; i++) {
      arrayEnters[i] = (int)(System.nanoTime() % 20 ) + 1;
    }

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

    //FER: Mostrar valors
    int numero = (int)(System.nanoTime() % 20 ) + 1;
    int numPos = 0;
    int index = arrayEnters.length - 1;

    while ((index >= 0)&&(arrayEnters[index] > numero)) {
      numPos++;
      index--;
    }

    //Una altra manera una mica mes intuitiva per principants (crec...)
//    for (int i = arrayEnters.length - 1; i >= 0; i--) {
//      if (arrayEnters[i] > numero) {
//        numPos++;
//      }  else {
//        break;
//      }
//    }
    
    System.out.println("Hi ha " + numPos + " posicions majors de " + numero + ".");
  }
}
