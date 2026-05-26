package clases2;

public class book2 {
   final private String titulo;
    private String autor;

    public book2(String titulo, String autor){
        this.titulo = titulo;
        this.autor = autor;
    }
    public void portada (){
        System.out.println(titulo + "\ncreado por: "+autor);
    }
    public String getTitulo(){
        return titulo;
    }
    


}
