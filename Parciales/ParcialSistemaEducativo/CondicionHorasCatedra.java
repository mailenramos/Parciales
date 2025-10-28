public class CondicionHorasCatedra extends Condicion{
    private double horas;

    public CondicionHorasCatedra(double h){
        this.horas = h;
    }

    public boolean cumple(Elemento e){
        return e.getHorasCatedra()>=this.horas;
    }
}
