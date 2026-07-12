package laboratori8.laberint.sol;

import java.util.TreeMap;
import java.util.Iterator;

public class Adventurer {

    private static final int MAX_ENCUMBRANCE = 15;

    public static final int OK_ACTION = 0;
    public static final int NO_SUCH_EXIT = 1;
    public static final int FULL_INVENTORY = 2;
    public static final int NO_SUCH_ITEM_INVENTORY = 3;
    public static final int NO_SUCH_ITEM_ROOM = 4;

    private String name = null;
    private Room currentLocation = null;
    private TreeMap<String,Item> items = new TreeMap<String,Item>();
    private int encumbrance = 0;

    /** Constructor de l'aventurer. Per defecte no té cap item a l'inventari.
     * @param name Nom de l'aventurer
     * @param startLocation Sala on inicia l'aventura.
     */
    public Adventurer(String name, Room startLocation) {
        this.name = name;
        this.currentLocation = startLocation;
    }

    /** Mètode accessor (lectura) del nom.
     * @return Nom de l'objecte.
     */
    public String getName() {
        return this.name;
    }


    /** Ordena a l'aventurer moure's en una sortida de la sala actual.
     * @param direction Cadena de text amb la direcció cap a on es vol moure.
     * @return OK_ACTION si tot correcte. NO_SUCH_EXIT si no existeix la sortida.
     */
    public int move(String exitName) {
        Room newRoom = this.currentLocation.nextRoom(exitName);
        if (null == newRoom)  return NO_SUCH_EXIT;
        this.currentLocation = newRoom;
        return OK_ACTION;
    }

    /** Ordena a l'aventurer agafar un item.
     * @param itemName Nom de l'item.
     * @return OK_ACTION si tot correcte. NO_SUCH_ITEM_ROOM s no existeix l'item. FULL_INVENTORY si inventori ple (apartat final)
     */
    public int pickUp(String itemName) {
       Item newItem = this.currentLocation.retrieveItem(itemName);
       if (null == newItem)  return NO_SUCH_ITEM_ROOM;
       if (MAX_ENCUMBRANCE < (this.encumbrance + newItem.getEncumbance())) {
           this.currentLocation.putItem(newItem);
            return FULL_INVENTORY;
       }
       this.items.put(newItem.getName().toLowerCase(), newItem);
       this.encumbrance += newItem.getEncumbance();
       return OK_ACTION;
    }

    /** Ordena a l'aventurer deixar caure un item.
     * @param itemName Nom de l'item.
     * @return OK_ACTION si tot correcte. NO_SUCH_ITEM_INVENTORY si l'aventurer no te aquest item.
     */
    public int drop(String itemName) {
       Item dropItem = this.items.remove(itemName);
       if (null == dropItem) return NO_SUCH_ITEM_INVENTORY;
       this.currentLocation.putItem(dropItem);
       this.encumbrance -= dropItem.getEncumbance();
       return OK_ACTION;
    }

    /** Obté la ubicaciṕ actual de l'aventurer.
     * @return Sala on es torba, per poder ser inspeccionada.
     */
    public Room getCurrentLocation() {
        return this.currentLocation;
    }
    
    /** Consulta l'inventori de l'aventurer.
     * @return Iterador sobre els items a l'inventori de l'aventurer.
     */
    public Iterator<Item> getInventoryIterator() {
      return this.items.values().iterator();
    }

}
