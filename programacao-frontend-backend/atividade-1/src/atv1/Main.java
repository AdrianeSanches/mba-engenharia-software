package atv1;

import java.time.LocalDate;

/**
 * Classe para testar o sistema de viagens.
 * No IntelliJ: clique com o botão direito neste arquivo → Run 'Main.main()'
 */
public class Main {

    public static void main(String[] args) {
        // --- Localidade (destino do pacote) ---
        Localidade grecia = new Localidade();
        grecia.setDescricao("Mykonos - Grécia");

        // --- Itens do pacote (herdam de ItemPacote) ---
        Hospedagem hotel = new Hospedagem();
        hotel.setNomeHotel("Once in Mykonos");
        hotel.setEndereco("Ornos Beach, Mykonos, Greece, Ornos 846 00, Grécia");
        hotel.setPreco(7200.00);

        TransladoAereo voo = new TransladoAereo();
        voo.setCompaniaAerea("Air France");
        voo.setNumeroVoo(1234);
        voo.setPreco(4500.00);

        LocacaoVeiculo carro = new LocacaoVeiculo();
        carro.setMarca("Porsche");
        carro.setModelo("Porsche Macan");
        carro.setPreco(2080.00);

        // --- Pacote: localidade + lista de itens ---
        Pacote pacoteVerao = new Pacote();
        pacoteVerao.setDescricao("Verão em Mykonos");
        pacoteVerao.setLocalidade(grecia);
        pacoteVerao.getItensPacote().add(hotel);
        pacoteVerao.getItensPacote().add(voo);
        pacoteVerao.getItensPacote().add(carro);

        // --- Contratação: agregação com o pacote ---
        Contratacao contrato = new Contratacao();
        contrato.setValor(hotel.getPreco() + voo.getPreco() + carro.getPreco());
        contrato.setDataContratacao(LocalDate.of(2026, 5, 19));
        contrato.setPacote(pacoteVerao);

        // --- Cliente: composição com lista de contratações ---
        Cliente adriane = new Cliente();
        adriane.setNome("Adriane Sanches");
        adriane.setDataNascimento(LocalDate.of(1996, 5, 25));
        adriane.getContratacoes().add(contrato);

        // --- Saída no console ---
        System.out.println("=== Sistema de Viagens ===");
        System.out.println("Cliente: " + adriane.getNome());
        System.out.println("Nascimento: " + adriane.getDataNascimento());
        System.out.println();

        for (Contratacao itemContrato : adriane.getContratacoes()) {
            System.out.println("Contratação em " + itemContrato.getDataContratacao() + " | Valor: R$ " + itemContrato.getValor());
            Pacote pacoteContratado = itemContrato.getPacote();
            System.out.println("  Pacote: " + pacoteContratado.getDescricao());
            System.out.println("  Destino: " + pacoteContratado.getLocalidade().getDescricao());
            System.out.println("  Itens do pacote:");

            for (ItemPacote item : pacoteContratado.getItensPacote()) {
                System.out.println("    - Preço: R$ " + item.getPreco() + detalheDoItem(item));
            }
            System.out.println();
        }
    }

    /** Mostra detalhes conforme o tipo real do item (polimorfismo). */
    private static String detalheDoItem(ItemPacote item) {
        if (item instanceof Hospedagem) {
            Hospedagem h = (Hospedagem) item;
            return " | Hotel: " + h.getNomeHotel();
        }
        if (item instanceof TransladoAereo) {
            TransladoAereo v = (TransladoAereo) item;
            return " | Voo " + v.getNumeroVoo() + " (" + v.getCompaniaAerea() + ")";
        }
        if (item instanceof LocacaoVeiculo) {
            LocacaoVeiculo carro = (LocacaoVeiculo) item;
            return " | Carro: " + carro.getMarca() + " " + carro.getModelo();
        }
        return "";
    }
}
