
package padroescomportamentais.visitor;

public class VisitanteInformacoes implements Visitante {

    @Override
    public void visitar(MusicaRap musica) {
        System.out.println("Música Rap: " + musica.getNome());
    }

    @Override
    public void visitar(MusicaTrap musica) {
        System.out.println("Música Trap: " + musica.getNome());
    }
}
