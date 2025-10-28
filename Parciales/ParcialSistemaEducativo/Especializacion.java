import java.util.ArrayList;
public class Especializacion extends Elemento {
    private ArrayList<Elemento>elementos;
    private double descuento;
    private static double maxDescuento=0.5;
    private Condicion c;
    
    public Especializacion(String nombre, double d,Condicion c){
        super(nombre);
        this.descuento=d;
        this.c=c;
        elementos=new ArrayList<>();
    }
    public double getDescuento() {
        return descuento;
    }
    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }
    public Condicion getCondicion() {
        return c;
    }
    public void setCondicion(Condicion c) {
        this.c = c;
    }
    public double getSumaPrecios(){//retorna suma de todos sus precios
        double suma = 0;
        for(Elemento hijo : elementos){
            suma+=hijo.getPrecio();
        }
        return suma;
    }
   
    public double getPrecio(){
        double suma = this.getSumaPrecios();
        double descuento = this.getDescuento() * this.getCantidadCursos();
        if(descuento>Especializacion.maxDescuento){
            descuento = Especializacion.maxDescuento;
        }
        return suma;
    }
     public int getCantidadCursos(){
        int total = 0;
        for(Elemento e : elementos){
            total += e.getCantidadCursos();
        }
        return total;
    }
    public ArrayList<String>getDocentes(){
        ArrayList<String>salida=new ArrayList<>();
        for(Elemento e:elementos){
            ArrayList<String>docentes=e.getDocentes();
            for(String d : docentes){
                if(!salida.contains(d)){
                    salida.add(d);
                }
            }
        }
        return salida;
    }

    public ArrayList<String>getPalabrasClave(){
        ArrayList<String>salida=new ArrayList<>();
        for(Elemento e:elementos){
            ArrayList<String>palabras=e.getPalabrasClave();
            for(String p : palabras){
                if(!salida.contains(p)){
                    salida.add(p);
                }
            }
        }
        return salida;
    }

    public double getHorasCatedra(){
       double totalhoras=0;
        for(Elemento e:elementos){
            totalhoras+=e.getHorasCatedra();
        }
        return totalhoras;
    }
    public void addElemento(Elemento e){
        if(c.cumple(e)){
            elementos.add(e);
        }
    }
    public Curso getCursoMasCaro(){
        Curso cursoCaro=null;
        double maxPrecio = -1;
        for(Elemento hijo : elementos){
            Curso cursoHijo = hijo.getCursoMasCaro();
            double precioActual = cursoHijo.getPrecio();
            if(precioActual > maxPrecio){
                maxPrecio = precioActual;
                cursoCaro=cursoHijo;
            }
        }
        return cursoCaro;
    }
    public ArrayList<Curso>buscar(Condicion c){//ANOTAR
        ArrayList<Curso>salida = new ArrayList<>();
        for(Elemento hijo:elementos){
            salida.addAll(hijo.buscar(c));
        }
        return salida;
    }
}
