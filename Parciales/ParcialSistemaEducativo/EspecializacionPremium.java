public class EspecializacionPremium extends Especializacion{
    public EspecializacionPremium(String nombre, double d,Condicion c){
        super(nombre, d, c);
    }
    public double getPrecio(){
        return super.getSumaPrecios();
    }
}
