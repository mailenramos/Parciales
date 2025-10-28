import java.util.ArrayList;
public class Curso extends Elemento{
    private double precio;
    private ArrayList<String>docentes;
    private double horasCatedra;
    private ArrayList<String>palabrasClave;

    public Curso(String nombre, double precio, double horasCatedra){
    super(nombre);
    this.precio=precio;
    this.horasCatedra=horasCatedra;
    docentes = new ArrayList<>();
    palabrasClave = new ArrayList<>();    
    }
    
    public Curso getCursoMasCaro(){
        return this;
    }
    public double getPrecio() {
        return this.precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public double getHorasCatedra() {
        return horasCatedra;
    }
    public void setHorasCatedra(double horasCatedra) {
        this.horasCatedra = horasCatedra;
    }
    public void addDocente(String d){
        if(!docentes.contains(d)){
            docentes.add(d);
        }
    }
    public int getCantidadCursos(){
        return 1;
    }
    @Override
    public ArrayList<String> getDocentes() {
        return new ArrayList<>(this.docentes);
    }
    @Override
    public ArrayList<String>getPalabrasClave(){
        return new ArrayList<>(this.palabrasClave);
    }
    @Override
    public ArrayList<Curso> buscar(Condicion c) {
        ArrayList<Curso> salida = new ArrayList<>();
        if(c.cumple(this)){
            salida.add(this);
        }
        return salida;
    }
}
