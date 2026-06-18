public class Casa {
    public static final char ESPACO = '.';
    public static final char PAREDE = 'x';
    public static final char CAVALO = 'C';
    public static final char SAIDA = 'S';

    public char conteudo;
    public boolean marcado;
    public int posicaoX;
    public int posicaoY;

    public Casa(char conteudo, int posicaoX, int posicaoY) {
        this.conteudo = conteudo;
        this.posicaoX = posicaoX;
        this.posicaoY = posicaoY;
        this.marcado = false;
    }

    @Override
    public String toString() {
        return "Casa(" + this.posicaoX + ", " + this.posicaoY + "): " + this.conteudo;
    }
}
