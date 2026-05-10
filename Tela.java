public class Tela {

    String titulo;
    String mensagemErro;
    String[] tela;
    String[] opcoes;

    boolean erro = false;

    public Tela(String titulo, String mensagemErro, String[] tela, String[] opcoes) {
        this.titulo = titulo;
        this.mensagemErro = mensagemErro;
        this.tela = tela;
        this.opcoes = opcoes;
    }

    public void printTela() {

        System.out.println("+===========================================================================+");

        if (erro) {
            System.out.println("||" + mensagemErro + "||");
        } else {
            System.out.println("||" + titulo + "||");
        }

        System.out.println("+===========================================================================+");

        for (String linha : tela) {
            System.out.println("||" + linha + "||");
        }

        System.out.println("+---------------------------------------------------------------------------+");

        for (String linha : opcoes) {
            System.out.println("||" + linha + "||");
        }

        System.out.println("+===========================================================================+");
    }
}