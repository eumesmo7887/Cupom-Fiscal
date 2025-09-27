package br.com.vinidev.Exercicio;

public class ImpressorCupom {
    private  String tracos(){
        String repeted = new String(new char[50]).replace("\0","-");
        return repeted +"\n";
    }
    private String cpfCnpj(String cpfcnpj){
        String newCnpj = "";
        if(cpfcnpj.length() == 11){
            newCnpj = cpfcnpj.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})","$1.$2.$3-$4");
        } else {
            newCnpj = cpfcnpj.replaceAll("(\\d{2})(\\d{3})(\\d{3})(\\d{4})(\\d{2})","$1.$2.$3/$4-$5");
        }
        return newCnpj;
    }
    public void imprimirCupom(Cupom cupom){
        //String tracos = "__________________________________________________ \n";
        StringBuilder conteudo = new StringBuilder();
        conteudo.append(tracos());
        conteudo.append(String.format("%-50s \n", cupom.nomeFantasia.toUpperCase()));
        Endereco end = cupom.endereco;
        conteudo.append( end.rua+" N° "+end.numero+"-"+end.complemento+"-CEP: "+end.cep+" \n" +
                end.cidade+"-Bairro: "+end.bairro+" Estado "+end.estado+"\n\n");
        conteudo.append(String.format("CNPJ:%-35s%s",cpfCnpj(cupom.cpf),cupom.data+"\n"));
        conteudo.append(String.format("IE:%-39s%s",cupom.ie,cupom.hora+"\n"));
        conteudo.append(String.format("IM: %-36sCCF:%s",cupom.im,cupom.ccf+"\n"));
        conteudo.append(String.format("                                        CDD:%s",cupom.cdd+"\n"));
        conteudo.append(tracos() +"\n");
        conteudo.append("CUPOM FISCAL \n\n");
        conteudo.append(String.format("ITEM COD. DESC.                              VALOR\n"));
        for (CupomItem item:cupom.itens){
            conteudo.append(String.format("%03d  %-5s%-32sR$ %s",item.ordem,item.sku,item.descricao,item.preco+"\n"));
        }
        conteudo.append(tracos());

        System.out.println(conteudo.toString());
    }

}
