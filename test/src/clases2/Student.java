package clases2;

public class Student {
    private int score;

    public Student(int score){
        this.setScore(score);
    }
    public void setScore(int score){
        if(score > 100){
            System.out.println("error: numero invalido");
        }
        else if(score >= 90){
            System.out.println("sobresaliente");
            this.score = score;
        }
        else if(score >=70){
            System.out.println("aprobado");
            this.score = score;
        }
        else if(score >= 60){
            System.out.println("regular");
            this.score = score;
        }
        else if(score < 0){
            System.out.println("error: numero invalido");
        }
        else{
            System.out.println("desaprobado");
            this.score = score;
        }
    }
    public boolean pasa(){
        if(score >=90){
            System.out.println("pasa");
            return true;
        }
        else if (score >=70){
            System.out.println("pasa");
            return true;
        }
        else if(score >= 60){
            System.out.println("recuperatorio");
            return false;
        }
        else{
            return false;
        }
    }
    public boolean aptoBeca(){
        return score >= 90;
    }
    public void datosStudent(){
        if(aptoBeca()){
            System.out.println("Obtiene beca");
        }
        else if(score < 0){
            System.out.println("error: numero invalido");
        }
        else {
            System.out.println("repite");
        }
    }
}
