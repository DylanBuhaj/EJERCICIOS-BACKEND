package clasesTest;

public class Studentjr extends Person {
    private int grade;
    public Studentjr(String name, int age, int grade){
        super(name, age);
        this.setGrade(grade);

    }
    public void setGrade(int grade){
        if(grade < 0){
            System.out.println("er: num invalid");
        }
        else if(grade >= 90){
            System.out.println("sobresaliente");
            this.grade = grade;
        }
        else if(grade >=70){
            System.out.println("aprobado");
            this.grade = grade;
        }
        else if(grade >= 60){
            System.out.println("regular");
            this.grade = grade;
        }
        else{
            System.out.println("desaprobado");
        }
    }
    public void study(boolean study){
        if(study && grade < 90){
            grade += 10;
        }
        else if (grade > 5) {
            grade -=5;
        }
    }
    public int getGrade(){
        return grade;
    }
}   
