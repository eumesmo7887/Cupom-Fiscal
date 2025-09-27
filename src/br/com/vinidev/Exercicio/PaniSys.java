package br.com.vinidev.Exercicio;

public class PaniSys {
    public static void main(String[] args) {
        GeradorDeCupom geradorDeCupom = new GeradorDeCupom();
        Cupom cupomGerado = geradorDeCupom.gerar();
        System.out.println(cupomGerado);


        ImpressorCupom impressorCupom = new ImpressorCupom();
        impressorCupom.imprimirCupom(cupomGerado);
    }
}
