
package padroescomportamentais.visitor;

public class MusicaTrap implements Musica {

    @Override
    public void aceitar(Visitante visitante) {
        visitante.visitar(this);
    }

    public String getNome() {
        return "M4";
    }
}
