
package padroescomportamentais.visitor;

public class Principal {

    public static void main(String[] args) {

        Musica rap = new MusicaRap();
        Musica trap = new MusicaTrap();

        Visitante visitante = new VisitanteInformacoes();

        rap.aceitar(visitante);
        trap.aceitar(visitante);
    }
}
