package laboratori8.laberint;

import java.util.StringTokenizer;
import java.util.Iterator;
import java.util.Scanner;

public class Main {

    private static final String orderMove[] = {"M","Moure"};
    private static final String orderPickup[] = {"A","Agafar"};
    private static final String orderDrop[] = {"D","Deixar"};
    private static final String orderInventory[] = {"I","Inventari"};
    private static final String orderHelp[] = {"H","Help"};
    private static final String orderQuit[] = {"Q","Quit"};

    private Adventurer adventurer = null;

    /** Inicia l'execució de l'aplicació.
     *
     */
    public void start() {
        Scanner lector = new Scanner(System.in);
        System.out.print("Selecciona el nom de l'aventurer: ");
        String name = lector.nextLine();
        this.adventurer = new Adventurer(name, createDungeon());
        boolean play = true;
        while (play) {
            System.out.println("-----------------------------------------------------------");
            System.out.println("Hola " + this.adventurer.getName() + " et trobes a:");
            scan();
            System.out.print("Què vols fer? ");
            String line = lector.nextLine();
            line.trim();
            StringTokenizer tokenizer = new StringTokenizer(line, " ");
            if ((2 < tokenizer.countTokens())||(1 > tokenizer.countTokens())) {
                System.out.println("Ordre incorrecta.");
            } else {
                String order = tokenizer.nextToken();
                String param = null;
                if (tokenizer.hasMoreTokens()) param = tokenizer.nextToken();
                //Moure
                if (simpleMatch(Main.orderMove,order)) {
                    if (null == param) System.out.println("On vols anar?");
                else {
                    int res = this.adventurer.move(param);
                    if (res == Adventurer.OK_ACTION) {
                      System.out.println("Et desplaçes en sentit " + param + ".");
                    } else {
                      System.out.println("No existeix cap sortida amb aquest nom.");
                    }
                }
                //Agafar
                } else if (simpleMatch(Main.orderPickup,order)) {
                    if (null == param) System.out.println("Què vols agafar?");
                    else {
                        int res = this.adventurer.pickUp(param);
                        if (res == Adventurer.OK_ACTION) {
                          System.out.println("Agafes l'item " + param + ".");
                        } else if (res == Adventurer.FULL_INVENTORY) {
                          System.out.println("Ja no pots agafar mes items. Has de deixar alguna cosa abans.");
                        } else {
                          System.out.println("A la sala no hi ha aquest item.");
                        }
                    }
                //Deixar
                } else if (simpleMatch(Main.orderDrop,order)) {
                    if (null == param) System.out.println("Què vols deixar?");
                    else {
                        int res = this.adventurer.drop(param);
                        if (res == Adventurer.OK_ACTION) {
                          System.out.println("Deixes caure l'item " + param + ".");
                        } else {
                          System.out.println("No disposes de cap item amb aquest nom.");
                        }
                    }
                //Inventori
                } else if (simpleMatch(Main.orderInventory,order)) {
                    if (null != param) System.out.println("Ordre incorrecta.");
                    else printInventory();
                //Help
                } else if (simpleMatch(Main.orderHelp,order)) {
                    if (null != param) System.out.println("Ordre incorrecta.");
                    else printHelp();
                //Quit
                } else if (simpleMatch(Main.orderQuit,order)) {
                    if (null != param) System.out.println("Ordre incorrecta.");
                    else {
                        play = false;
                        System.out.println("Abandonant la partida...");
                    }
                } else {
                    System.out.println("No reconec l'ordre.");
                }
            }
        }
    }

    /** Mostra l'inventori en pantalla.
     *
     */
    private void printInventory() {
        String inventory = "";
        Iterator<Item> itItems = this.adventurer.getInventoryIterator();
        if (itItems.hasNext() == false) inventory = "No tens cap item.\n";
        else {
            while (itItems.hasNext()) {
                Item item = itItems.next();
                inventory +=  "[" + item.getName() + ", valor " + item.getValue() + ", car " + item.getEncumbance() + "] " + item.getDescription() + "\n";
            }
        }
        System.out.print(inventory);
    }

    /** Crea el laberint que s'usarà.
     * @return Sala que es considera inicial per l'aventurer.
     */
    private Room createDungeon() {
        //Crear les sales
        Room startRoom = new Room("Exterior", "Una gran obertura al costat de la muntanya permet entrar al laberint.");
        Room entrance = new Room("Entrada","La boca de la cova condueix cap a una bifurcació en extrems oposats.");
        Room mainCave = new Room("Caverna Principal","Una enorme caverna s'obre al teu davant. Terra i sostre es troben plens d'estalagmites i estalactites.");
        Room deadEnd = new Room("Cul de sac","El passadís acaba abruptament en un munt de rocs producte d'una esllevissada.");

        //Connexions entre sales
        startRoom.connect(entrance, "Entrada");
        entrance.connect(startRoom, "Sortida");
        entrance.connect(deadEnd, "Esquerra");
        deadEnd.connect(entrance, "Recular");
        entrance.connect(mainCave, "Dreta");
        mainCave.connect(entrance, "Passatge");

        //Posar items a sales
        Item item = new Item("Capsa", "Una capsa de fusta tancada.");
        item.setValue(10);
        item.setEncumbrance(15);
        entrance.putItem(item);

        item = new Item("Moneda", "Una antiga moneda d'or.");
        item.setValue(100);
        item.setEncumbrance(1);
        deadEnd.putItem(item);
        //Fi
        return startRoom;
    }

    /** Compara un string a un conjunt de cadenes de text. Aquest mètode només fa
     * el coid menys farragós
     */
    private boolean simpleMatch(String[] base, String text) {
        for (int i = 0; i < base.length; i++) {
            if (base[i].equalsIgnoreCase(text)) return true;
        }
        return false;
    }

    /** Mostra l'ajut per pantalla.
     */
    private void printHelp() {
        System.out.println("Opcions:");
        System.out.println("[A]gafar <item>     [D]eixar <item>");
        System.out.println("[M]oure <direcció>  [H]elp (ajut)");
        System.out.println("[I]nventori         [Q]uit (abandonar)");
    }

    /** Mostra el contingut d'una sala.
     */
    private void scan() {
        Room currentLocation = adventurer.getCurrentLocation();
        String view = "[" + currentLocation.getName() + "]\n";
        view += currentLocation.getDescription() + "\n";
        Iterator<Item> itItems = currentLocation.getItemIterator();
        if (itItems.hasNext() == false) {
            view += "No hi ha res interessant a la sala.\n";
        } else {            
            while (itItems.hasNext()) {
                Item item = itItems.next();
                view += "Pots veure que hi ha un item [" + item.getName() + "].\n";
            }
        }
        view += "Sortides:";
        Iterator<String> itExitNames = currentLocation.getExitIterator();
        while (itExitNames.hasNext()) {
            String exit = itExitNames.next();
            view += " " + exit;
        }
        System.out.println(view);
    }

    /** Mètode main. Simplement instancia Main i crida start(),
     */
    public static void main(String args[]) {
        Main tui = new Main();
        tui.start();
    }

}
