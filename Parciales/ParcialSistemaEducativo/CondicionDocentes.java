public class CondicionDocentes extends Condicion{
    int cantDocentesMin;

    public CondicionDocentes(int cant){
        this.cantDocentesMin=cant;
    }

    public boolean cumple(Elemento e){
        return e.getDocentes().size()>=cantDocentesMin;
    }
}
