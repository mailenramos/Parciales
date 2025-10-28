import java.util.ArrayList;
public abstract class Elemento{
    private String nombre;

    public Elemento(String nombre){
        this.nombre=nombre;
    }

    public abstract double getPrecio();
    public abstract int getCantidadCursos();
    public abstract double getHorasCatedra();
    public abstract Curso getCursoMasCaro();
    public abstract ArrayList<String> getPalabrasClave();
    public abstract ArrayList<String>getDocentes();
    public abstract ArrayList<Curso>buscar(Condicion c);

    public boolean contienePalabra(String p){
        return this.getPalabrasClave().contains(p);
    }
}