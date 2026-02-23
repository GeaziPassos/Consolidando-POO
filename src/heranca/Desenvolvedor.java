package heranca;

public class Desenvolvedor extends Funcionario{
    public String linguagemPrincipal;

    public void getInfo(){
        System.out.println(nome);
        System.out.println(cpf);
        System.out.println(linguagemPrincipal);
    }
}
