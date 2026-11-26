
package padroescomportamentais.visitor;

public class MusicaRap implements Musica {

    @Override
    public void aceitar(Visitante visitante) {
        visitante.visitar(this);
    }

    public String getNome() {
        return "Frio";
    }
}
