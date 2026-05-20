package atv1;

import java.util.ArrayList;
import java.util.List;

public class Pacote {
    private String descricao;
    private Localidade localidade;
    private List<ItemPacote> itensPacote = new ArrayList<>();

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao){
        this.descricao = descricao;
    }

    public Localidade getLocalidade() {
        return localidade;
    }

    public void setLocalidade(Localidade localidade) {
        this.localidade = localidade;
    }

    public List<ItemPacote> getItensPacote() {
        return itensPacote;
    }

    public void setItensPacote(List<ItemPacote> itensPacote) {
        this.itensPacote = itensPacote;
    }
}
