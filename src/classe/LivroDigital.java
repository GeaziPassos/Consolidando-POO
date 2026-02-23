package classe;

public class LivroDigital {
    String titulo;
    String autor;
    double tamanhoMB;
    int paginasLidas = 0;

    public void abrirLivro(){
        System.out.println("--LIVRO ABERTO--");
    }

    public void registrarLeitura(int paginasLidas){
        this.paginasLidas += paginasLidas;
    }

}
