public class CondicionPorPrecio extends Condicion{
    private double precioMax;
    
    public CondicionPorPrecio(double precioMax){
        this.precioMax=precioMax;
    }

    public boolean cumple(Elemento e){
        return e.getPrecio()<precioMax;
    }
}
