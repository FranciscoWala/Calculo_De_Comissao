package br.senai.sp.jandira.comissoes.model;

import java.util.Scanner;

public class Vendedor {

    //Variáveis:
    String nomeDoVendedor;
    double totalDeVendas;
    double percentualDeComissao;
    double valorDaComissao;

    public void obterDadosDoVendedor(){

        Scanner leitor = new Scanner(System.in);

        //obtendo os dados dos vendedores
        System.out.println("**CALCULADORA DE COMISSÕES**");
        System.out.println("-----------------------------");

        //obtendo nome do vendedor
        System.out.print("Nome do vendedor: ");
        nomeDoVendedor = leitor.nextLine();

        //obtendo total de vendas
        System.out.print("Total de vendas do(a) " + nomeDoVendedor + ":");
        totalDeVendas = leitor.nextDouble();

        calcularComissao();

    }
    public void calcularComissao(){
        if(totalDeVendas < 20000){
            percentualDeComissao = 5;
        } else {
            percentualDeComissao = 10;
        }
        //cálculo de valor da comissao
        valorDaComissao = totalDeVendas * percentualDeComissao /100;

        exibirDadosDeCalculoDeComissao();

    }
    public void exibirDadosDeCalculoDeComissao(){
        System.out.println("--------------------");
        System.out.println("NOME DO VENDEDOR: " + nomeDoVendedor);
        System.out.println("TOTAL DE VENDAS: R$" + totalDeVendas);
        System.out.println("PERCENTUAL DE COMISSÃO: " + percentualDeComissao + "%" );
        System.out.println("VALOR DA COMISSÃO: " + valorDaComissao);
        System.out.println("--------------------");


    }

}
