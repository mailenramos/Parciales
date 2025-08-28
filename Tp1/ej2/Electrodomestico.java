public class Electrodomestico {
    String nombre;
    String color;
    double consumoEnergetico;
    int precioBase;
    double peso;
    double consumoMenor=45;

    public Electrodomestico(String nombre, String color, double consumoEnergetico, int precioBase, double peso){
        this.nombre=nombre;
        this.color = color;
        this.consumoEnergetico = consumoEnergetico ;
        this.precioBase = precioBase;
        this.peso = peso;
    }
    public Electrodomestico(){
        this(" ");
    }
    
    public Electrodomestico(String nombre){
        this(nombre, "gris plata");
    }

    public Electrodomestico(String nombre, String color){
        this(nombre , color  ,45);
    }

    public Electrodomestico(String nombre, String color, double consumoEnergetico){
        this(nombre,color,consumoEnergetico,100);
    }

    public Electrodomestico(String nombre, String color, double consumoEnergetico, int precioBase){
         this(nombre,color,consumoEnergetico,precioBase,2);
    }
   
    public String getNombre(){
        return this.nombre;
    }
    public double getConsumo(){
        return this.consumoEnergetico;
    }

    public boolean EsBajoConsumo(){
        return this.consumoEnergetico<consumoMenor;
    }
    public void setConsumo(double consumoEnergetico){
        this.consumoEnergetico=consumoEnergetico;
    }

    public double calcularBalance(){
        return this.precioBase/this.peso; 
    }

    public boolean esAltaGama(){
        return this.calcularBalance()>3;
    }

}
