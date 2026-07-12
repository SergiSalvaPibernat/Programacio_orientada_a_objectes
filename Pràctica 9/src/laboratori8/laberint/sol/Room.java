package laboratori8.laberint.sol;

import java.util.Map;
import java.util.HashMap;
import java.util.Iterator;

public class Room {

    private String name = null;
    private String description = null;
    private Map<String,Item> items = new HashMap<String,Item>();

    //Relacio qualificada. La clau es la direccio i el valor la nova sala desti
    private Map<String,Room> exits = new HashMap<String,Room>();

    /**
     * Constructor d'una sala. Per defecte, no té cap sortida.
     * @param name Nom de la sala.
     * @param description Descripció de la sala.
     */
     public Room(String name, String description) {
         this.name = name;
         this.description = description;
     }

    /** Mètode accessor (lectura) del nom.
     * @return Nom de l'objecte.
     */
    public String getName() {
        return this.name;
    }

    /** Mètode accessor (lectura) de la descripció.
     * @return Descripció de l'objecte.
     */
    public String getDescription() {
        return this.description;
    }
    
    /** Mètode accessor (escriptura) dels l'items de la sala.
     * @param item Item que hi ha a la sala.
     */
    public void putItem(Item item) {
        String itemName = item.getName().toLowerCase();
        this.items.put(itemName, item);
    }

    /** Cerca un item amb un cert nom a la sala i el recupera. Aquest deixa d'estar a la sala.
     * @return Item a la sala, null si no existeix cap amb aquest nom.
     */
    public Item retrieveItem(String itemName) {
        return this.items.remove(itemName.toLowerCase());
    }

    /** Llista els items existents.
     * @returnIterador sobre els items existents a la sala.
     */
    public Iterator<Item> getItemIterator() {
      return this.items.values().iterator();
    }
    
    /**
     * Connecta unidereccionalment aquesta sala amb una altra.
     * @param destination Sala destí.
     * @param exitName Nom de la sortida per on es va a la sala destí.
     */
    public void connect(Room destination, String exitName) {
        this.exits.put(exitName.toLowerCase(), destination);
    }

    /** Retorna la sala on es va a parar usant una sortida concreta.
     *
     * @param exitName Cadena de text amb la sortida cap on es vol anar.
     * @return Nova sala, o null si no és possible anar-hi.
     */
    public Room nextRoom(String exitName) {
        return this.exits.get(exitName.toLowerCase());
    }

    /** Llista totes les sortides possibles des d'aquesta sala
     * @return Iterador sobre els noms de totes les sortides disponibles.
     */
    public Iterator<String> getExitIterator() {
      return this.exits.keySet().iterator();
    }

       
}
