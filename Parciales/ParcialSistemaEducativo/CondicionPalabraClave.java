public class CondicionPalabraClave extends Condicion{
    private String palabraClave;

    public CondicionPalabraClave(String palabraClave){
        this.palabraClave=palabraClave;
    }

    public boolean cumple(Elemento e){
        return e.contienePalabra(palabraClave);
    }
}