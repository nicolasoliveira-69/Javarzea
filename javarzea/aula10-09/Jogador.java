public class Jogador {
    private String nome;
    private char simbolo;
    private int id;

    public Jogador(String nome,  char simbolo, int id) {
        this.nome = nome;
        this.simbolo = simbolo;
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(char simbolo) {
        this.simbolo = simbolo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Jogador [nome=" + nome + ", simbolo=" + simbolo + ", id=" + id + "]";
    }
    

}