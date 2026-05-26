package clases2;

public class Rectangule {
    private int lado;
    private int altura;
    public Rectangule(int lado, int altura){
        this.setLado(lado);
        this.setAltura(altura);
    }
    public void setLado(int lado){
        if(lado >= 0){
            this.lado = lado;
        }
        else{
            System.out.println("dato invalido");
        }
    }
    public void setAltura(int altura){
        if(altura >= 0){
            this.altura = altura;
        }
        else{
            System.out.println("dato invalido");
        }
    }
    public void areaAndPerimetro(){
        int area = lado*altura;
        int perimetro = 2*(lado+altura);
        System.out.println("El area del rectangulo dado es: "+area+"\nEl perimetro del rectangulo dado es: "+perimetro);
    }
}
