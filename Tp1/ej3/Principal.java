public class Principal {
    public static void main(String[] args) {
        PuntoGeometrico p1 = new PuntoGeometrico(2,4);
        PuntoGeometrico p2 = new PuntoGeometrico(6,8);
        System.out.println(p1.calcularDistanciaEuclidea(p1,p2) );
    }
}   
