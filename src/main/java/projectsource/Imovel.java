package projectsource;

public class Imovel {
    private static int contadorRegistro = 0;
    private int codigoRegistro;
    private ContaEnergia [] contaEnergia;
    private int quantidadeContas;
    
    public Imovel(){
        contadorRegistro++;
        this.codigoRegistro = contadorRegistro;
        this.contaEnergia = new ContaEnergia [12];
        this.quantidadeContas = 0;
    }
    
    public void adicionarContaEnergia(ContaEnergia novaConta){
        if (quantidadeContas >= contaEnergia.length){
            throw new IllegalStateException ("Limite de 12 contas atingidas para este imóvel.");
        }
        contaEnergia[quantidadeContas] = novaConta;
        quantidadeContas++;
    }
    
    public double calculaValorMedioContas(){
        if (quantidadeContas == 0){
            return 0.0;
        }
        
        double soma = 0.0;
        for (int i  = 0; i < quantidadeContas; i++){
             soma += contaEnergia[i].calcularValorConsumoConta();
        }
        
        return soma / quantidadeContas;
    }
    
    public double contaMaisCara(){        
        if (quantidadeContas == 0){
            return 0.0;
        }
        
        double maiorValor = contaEnergia[0].calcularValorConsumoConta();
        
        for (int i = 1; i < quantidadeContas; i++){
            double valorAtual = contaEnergia[i].calcularValorConsumoConta();
        
            if (valorAtual > maiorValor){
                maiorValor = valorAtual;
            }
        }
        
        return maiorValor;
    }
    
    public ContaEnergia[] resumoContasValorAcimaDaMedia(){
        
        double valorMedio = this.calculaValorMedioContas();
        int quantidadeContasAcimaDaMedia = 0;
        
        for (int i = 0; i < quantidadeContas; i++){
            double valorAtual = contaEnergia[i].calcularValorConsumoConta();
            
            if (valorAtual > valorMedio){
                quantidadeContasAcimaDaMedia++;
            }
        }

        ContaEnergia[] resultadoFinal = new ContaEnergia[quantidadeContasAcimaDaMedia];
        int posicao = 0;
        
        for (int i = 0; i < quantidadeContas; i++){
            double valorAtual = contaEnergia[i].calcularValorConsumoConta();
            
            if (valorAtual > valorMedio){
                resultadoFinal[posicao] = contaEnergia[i];
                posicao++;
            }
        }
        
        return resultadoFinal;
    }
    
    public ContaEnergia getContaPorMes(String mes){
        
        for (int i = 0; i < quantidadeContas; i++){
            if (contaEnergia[i].getMesConta().equalsIgnoreCase(mes)){
                return contaEnergia[i];
            }
        }
        
        return null;
    }
    
    @Override
    public String toString(){
        String resumo = "=== Imóvel Cód. " + this.codigoRegistro + " ===\n";
        
        if (quantidadeContas == 0){
            return resumo + "Nenhuma conta cadastrada.";
        }
        
        for (int i = 0; i < quantidadeContas; i++){
            resumo += this.contaEnergia[i] + "\n";
        }
        
        return resumo;
    }
    
}
