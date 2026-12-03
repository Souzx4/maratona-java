package maratonajava.EblocosDeInicializacao.dominio;

public class Anime {
    private String nome;
    private int[] episodios;
    // 1. alocado espaço em memoria pro objeto
    // 2. cada atributo de classe é criado e inicializado com valores  default ou quer for passado
    // 3. o bloco de inicializacao é executado
    // 4. o construtor é executado
    {
        System.out.println("dehtro do bloco de iniciliazação");
    }
    public Anime(String nome) {
        this.nome = nome;
    }

    public Anime() {
        episodios = new int[100];
        for (int i = 0; i < episodios.length; i++){
            episodios[i] = i+1;
        }
        for (int episodio: this.episodios) {
            System.out.print(episodio + " ");
        }
    }

    public String getNome() {
        return nome;
    }

    public int[] getEpisodios() {
        return episodios;
    }
}
