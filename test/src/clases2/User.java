package clases2;

public class User {
    private String userName;
    private String contraseña;

    public User (String userName, String contraseña){
        this.setPassword(contraseña);
        this.setUsername(userName);
       
    }
    public void setUsername(String userName){
              if(userName != null && !userName.isEmpty()){
            this.userName = userName;
        }
        else{
            System.out.println("no valido");
        }
    }
    public void setPassword(String contraseña){
           if(contraseña != null && !contraseña.isEmpty()){
            this.contraseña = contraseña;
        }
        else{
            System.out.println("no valido");
        }
    }

    public boolean checkUsernameAndContraseña(String checkUserName, String checkContraseña){
        if(checkUserName.equals(userName) && checkContraseña.equals(contraseña)){
        System.out.println("iniciando sesion...");
            return true;
        }
        else {
            System.out.println("usuario o contraseña incorrectos.");
            return false;
        }
    }
}
