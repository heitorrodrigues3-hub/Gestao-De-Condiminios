package projectsource;

import java.util.Arrays;
import java.util.Locale;

public class App {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US); 
        
        // 1. Cria o vetor com 5 vagas e instancia cada Imóvel
        Imovel[] imoveis = new Imovel[5];
        for (int i = 0; i < imoveis.length; i++){
            imoveis[i] = new Imovel();
        }
        
        // --- IMÓVEL 1 (8 contas: Jan a Ago) ---
        imoveis[0].adicionarContaEnergia(new ContaEnergia(100, 150, "Janeiro"));   // 50 kWh (isento)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(150, 210, "Fevereiro")); // 60 kWh (isento)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(210, 320, "Março"));     // 110 kWh (com taxas)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(320, 390, "Abril"));     // 70 kWh (isento)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(390, 440, "Maio"));      // 50 kWh (isento)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(440, 560, "Junho"));     // 120 kWh (com taxas)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(560, 620, "Julho"));     // 60 kWh (isento)
        imoveis[0].adicionarContaEnergia(new ContaEnergia(620, 680, "Agosto"));    // 60 kWh (isento)

        // --- IMÓVEL 2 (6 contas: Jan a Jun) ---
        imoveis[1].adicionarContaEnergia(new ContaEnergia(10, 40, "Janeiro"));     // 30 kWh
        imoveis[1].adicionarContaEnergia(new ContaEnergia(40, 75, "Fevereiro"));   // 35 kWh
        imoveis[1].adicionarContaEnergia(new ContaEnergia(75, 110, "Março"));      // 35 kWh
        imoveis[1].adicionarContaEnergia(new ContaEnergia(110, 140, "Abril"));     // 30 kWh
        imoveis[1].adicionarContaEnergia(new ContaEnergia(140, 240, "Maio"));      // 100 kWh (com taxas)
        imoveis[1].adicionarContaEnergia(new ContaEnergia(240, 280, "Junho"));     // 40 kWh
  
        // --- IMÓVEL 3 (7 contas: Jan a Jul) ---
        imoveis[2].adicionarContaEnergia(new ContaEnergia(500, 650, "Janeiro"));   // 150 kWh (com taxas)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(650, 790, "Fevereiro")); // 140 kWh (com taxas)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(790, 870, "Março"));     // 80 kWh (isento)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(870, 955, "Abril"));     // 85 kWh (isento)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(955, 1120, "Maio"));     // 165 kWh (com taxas)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(1120, 1200, "Junho"));   // 80 kWh (isento)
        imoveis[2].adicionarContaEnergia(new ContaEnergia(1200, 1285, "Julho"));   // 85 kWh (isento)
        
        // --- IMÓVEL 4 (10 contas: Jan a Out) ---
        imoveis[3].adicionarContaEnergia(new ContaEnergia(50, 50, "Janeiro"));      // 0 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(50, 115, "Fevereiro"));   // 65 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(115, 225, "Março"));      // 110 kWh (com taxas)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(225, 270, "Abril"));      // 45 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(270, 355, "Maio"));       // 85 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(355, 485, "Junho"));      // 130 kWh (com taxas)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(485, 515, "Julho"));      // 30 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(515, 655, "Agosto"));     // 140 kWh (com taxas)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(655, 730, "Setembro"));   // 75 kWh (isento)
        imoveis[3].adicionarContaEnergia(new ContaEnergia(730, 895, "Outubro"));    // 165 kWh (com taxas)

        // --- IMÓVEL 5 (12 contas completas: Jan a Dez) ---
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1000, 1110, "Janeiro"));   // 110 kWh (com taxas)
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1110, 1200, "Fevereiro")); // 90 kWh (com taxas)
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1200, 1280, "Março"));     // 80 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1280, 1350, "Abril"));     // 70 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1350, 1410, "Maio"));      // 60 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1410, 1475, "Junho"));     // 65 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1475, 1545, "Julho"));     // 70 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1545, 1625, "Agosto"));    // 80 kWh
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1625, 1714, "Setembro"));  // 89 kWh (limite da isenção)
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1714, 1830, "Outubro"));   // 116 kWh (com taxas)
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1830, 1970, "Novembro"));  // 140 kWh (com taxas)
        imoveis[4].adicionarContaEnergia(new ContaEnergia(1970, 2130, "Dezembro"));  // 160 kWh (com taxas)
        
        /* 2. Exibição completa e indicadores de cada imóvel.
        
        for (int i = 0; i < imoveis.length; i++){
            
            System.out.println(imoveis[i]);
            System.out.printf("Valor médio das contas: R$ %.2f\n", imoveis[i].calculaValorMedioContas());
            System.out.printf("Conta mais cara do período: R$ %.2f\n", imoveis[i].contaMaisCara());
            
            System.out.println("\n--- Contas acima da média deste imóvel ---");
            ContaEnergia[] acimaDaMedia = imoveis[i].resumoContasValorAcimaDaMedia();
            for (int j = 0; j < acimaDaMedia.length; j++){
                System.out.println(acimaDaMedia[j]);
            }
            
        }*/
        
        
        //Para você, que está testando o código, caso queira comparar contas de energia, siga os passos abaixo.
        
        /*
        1. Crie uma váriavel do tipo ContaEnergia e coloque a posição do imóvel seguido por ".getContaPorMes" e passe como parâmetro o mês 
        da conta associado àquele imóvel que você quer fazer a comparação.
        
        2. Faça novamente o passo 1, porém agora com outro mês.
        
        3. chame o método ".comparaValorContaEnergia()", inserindo um dos meses antes do "." (ponto final)
        e passe como parâmetro o outro mês associado.
        
        SEGUE EXEMPLO LOGO ABAIXO.
        
        ContaEnergia marco = imoveis[0].getContaPorMes("Março");
        ContaEnergia abril = imoveis[0].getContaPorMes("Abril");
        
        if (marco != null && abril != null){
            System.out.println(marco.comparaValorContaEnergia(abril));
        }*/
        
        //Caso queira saber as contas de um único imóvel.
        System.out.println("" + imoveis[0]);
        System.out.printf("Valor médio das contas do imóvel: %.2f\n", imoveis[0].calculaValorMedioContas());
        System.out.printf("Conta com maior valor: %.2f\n\n", imoveis[0].contaMaisCara());
        
        ContaEnergia[] contas = imoveis[0].resumoContasValorAcimaDaMedia();
        
        System.out.print("Contas com valor acima da média\n");
        for (int i = 0; i < contas.length; i++){
            System.out.println("" + contas[i]);
        }

    }
}
