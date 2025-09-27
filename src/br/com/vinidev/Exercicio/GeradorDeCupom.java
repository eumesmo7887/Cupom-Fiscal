package br.com.vinidev.Exercicio;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

public class GeradorDeCupom {

    public Cupom gerar(){
        Cupom cupom = new Cupom();
        cupom.data = LocalDate.now();
        cupom.hora = LocalTime.now().truncatedTo(ChronoUnit.SECONDS);
        cupom.nomeFantasia = "Padaria do Natan";

        Endereco endereco = new Endereco();
        endereco.rua = "Rua Mangaratiba";
        endereco.numero = "29";
        endereco.complemento = "Lote 12";
        endereco.bairro = "Praia";
        endereco.cidade = "Angra Dos Reis";
        endereco.estado = "Ba";
        endereco.cep = "48398354";

        cupom.endereco = endereco;



        cupom.cdd = 123456;
        cupom.ccf = 873456;
        cupom.cpf = "12885788477";
        cupom.ie = "535635";
        cupom.im = "435899";


        CupomItem item1 = new CupomItem();
        item1.ordem = 1;
        item1.sku = 453;
        item1.descricao = "cachaça";
        item1.preco = 28.59;
        item1.und = "L";
        item1.quantidade = 1.0;
        item1.subtotal = 18.24;

        cupom.itens.add(item1);

        CupomItem item2 = new CupomItem();
        item2.ordem = 2;
        item2.sku = 453;
        item2.descricao = "Morango";
        item2.preco = 9.80;
        item2.und = "L";
        item2.quantidade = 1.0;
        item2.subtotal = 18.24;

        cupom.itens.add(item2);

        return cupom;
    }
}
