package Encapsulamento;

public class Cofre {
    private int senhaNumerica;

    public boolean validarAcesso(int tentativa){
        if (tentativa == senhaNumerica){
            return true;
        }else{
            return false;
        }
    }

}
