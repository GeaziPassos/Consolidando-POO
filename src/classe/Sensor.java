package classe;

public class Sensor {
    String localizacao;
    double valorAtual;

    public void lerDados(){
        System.out.println("Localização: " + localizacao);
        System.out.println("Valor atual: " + valorAtual);
    }

    public void alertar(){
        if (valorAtual > 40) {
            System.out.println("ALERTA: temperatura acima de 40°C" + "\nTemperatura: " + valorAtual + "°C");
        }
    }

}
