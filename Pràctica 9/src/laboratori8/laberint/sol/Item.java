package laboratori8.laberint.sol;

public class Item {

    private String name = null;
    private String description = null;
    private int value = 0;
    private int encumbrance = 0;

    /** Constructor d'un item que pot manipular l'aventurer. Per defecte, el
     * seu valor i carrega és 0.
     * 
     * @param name Nom de l'item.
     * @param description Descripció més llarga.
     */
    public Item(String name, String description) {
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

    /** Mètode accessor (escriptura) del valor.
     * @param value Valor de l'objecte.
     */
    public void setValue(int value) {
        this.value = value;
    }

    /** Mètode accessor (lectura) del valor.
     * @return Valor de l'objecte.
     */
    public int getValue() {
        return this.value;
    }

    /** Mètode accessor (escriptura) de la carrega.
     * @param enc Carrega de l'objecte.
     */
    public void setEncumbrance(int enc) {
        this.encumbrance = enc;
    }

    /** Mètode accessor (lectura) de la carrega.
     * @return Carrega de l'objecte.
     */
    public int getEncumbance() {
        return this.encumbrance;
    }

}
