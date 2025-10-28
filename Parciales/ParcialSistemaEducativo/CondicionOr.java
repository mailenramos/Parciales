public class CondicionOr extends Condicion{
    private Condicion c1,c2;

    public CondicionOr(Condicion c1, Condicion c2){
        this.c1 = c1;
        this.c2=c2;
    }

    public boolean cumple(Elemento e){
        return c1.cumple(e) || c2.cumple(e);
    }
}
