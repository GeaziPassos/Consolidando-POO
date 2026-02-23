package Encapsulamento;

public class Filme {
    private double nota;

    public void setNota(double nota){
        if (nota >= 0 && nota <= 5){
            this.nota = nota;
        }else{
            System.out.println("Nota invalida, informe um valor entre 1 e 5");
        }
    }

}
