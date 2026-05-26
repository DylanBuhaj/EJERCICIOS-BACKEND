package clases;
public class book {

    private String author;
    private String tittle;

    public book (String author, String tittle){
        this.author = author;
        this.setTittle(tittle);
    }
    public void mostrarDatos(){
        System.out.println("autor: "+author+"\ntitulo: "+tittle);
    }
    public void setTittle(String tittle){
        
        
        if(tittle != null && !tittle.isEmpty()){
            this.tittle = tittle;
        }
        else{
            System.out.println("no valido");
        }
    }
    public String getTittle(){
            return tittle; 
    }
}

