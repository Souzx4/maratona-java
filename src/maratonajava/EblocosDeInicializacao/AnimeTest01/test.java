package maratonajava.EblocosDeInicializacao.AnimeTest01;

import maratonajava.EblocosDeInicializacao.dominio.Anime;
public class test {
    public static void main(String[] args) {
        Anime anime = new Anime();
        System.out.println(anime.getEpisodios());

        for (int episodio : anime.getEpisodios()){
            System.out.print(episodio + " ");
        }
    }
}
