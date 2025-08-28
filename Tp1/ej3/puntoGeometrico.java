class PuntoGeometrico{
    int x;
    int y;

    public PuntoGeometrico(int x, int y){
        this.x = x;
        this.y = y;
    }

    public PuntoGeometrico(){
        this.x=0;
        this.y=0;
    }
    //Distancia^2=(x1-x2)^2 - (y1-y2)^2
    public String calcularDistanciaEuclidea(PuntoGeometrico p1, PuntoGeometrico p2){
        int x1 = p1.getX();
        int y1 = p1.getY();
        int x2 = p2.getX();
        int y2 = p2.getY();
        double distancia = Math.sqrt(Math.pow(x1 - x2, 2) + Math.pow(y1 - y2, 2));
        return "Distancia = " + distancia;
    }

    public void desplazar(int x, int y){
        this.x = x;
        this.y = y;
    }

    public String getDatos(){
        return "X= "+this.getX()+" Y= "+this.getY();
    }

    public int getY(){
        return this.y;
    }

    public int getX(){
        return this.x;
    }
}