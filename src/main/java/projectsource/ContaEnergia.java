package projectsource;

public class ContaEnergia{
    private int leituraAnterior;
    private int leituraAtual;
    private int consumoContaMensal;
    private String mesConta;
    
    public void setLeituraAnterior(int leituraAnterior) {
        if(this.leituraAtual < leituraAnterior){
            throw new IllegalArgumentException("Não foi possível atribuir o valor de leitura.");
        }
        this.leituraAnterior = leituraAnterior;
        calcularConsumoContaMensal();
    }

    public int getLeituraAnterior() {
        return leituraAnterior;
    }

    public void setLeituraAtual(int leituraAtual) {
        if (this.leituraAnterior > leituraAtual) {
            throw new IllegalArgumentException("Não foi possível atribuir o valor de leitura.");
        }
        this.leituraAtual = leituraAtual;
        calcularConsumoContaMensal();
    }

    public int getLeituraAtual() {
        return leituraAtual;
    }
    
    public void setMesConta(String mesConta){
        this.mesConta = mesConta;
    }
    
    public String getMesConta(){
        return mesConta;
    }
    
    private void calcularConsumoContaMensal(){     
        this.consumoContaMensal = leituraAtual - leituraAnterior;
    }
    
    public int getConsumoContaMensal(){
        return consumoContaMensal;  
    }
    
    public ContaEnergia(int leituraAnterior, int leituraAtual, String mesConta) {
        
        if (leituraAnterior > leituraAtual) {
            throw new IllegalArgumentException("Não foi possível calcular o consumo da conta.");
        }

        this.leituraAtual = leituraAtual;
        this.leituraAnterior = leituraAnterior;
        this.mesConta = mesConta;
        calcularConsumoContaMensal();
    }
    
    public double calcularValorConsumoConta() {
        double resultadoFinal;
        double resultadoConsumo = consumoContaMensal * 0.92;
        
        if (consumoContaMensal < 90) {
            resultadoFinal = resultadoConsumo;
        } 
        
        else {
            double consumoContaTotal = resultadoConsumo + resultadoConsumo * (2.50 / 100.00);
            resultadoFinal = consumoContaTotal + consumoContaTotal * (22.00 / 100.00);
        }
        
        return resultadoFinal;
    }
    
    public ContaEnergia comparaValorContaEnergia(ContaEnergia outraConta){
        double valorDestaConta = this.calcularValorConsumoConta();
        double valorOutraConta = outraConta.calcularValorConsumoConta();
        
        if (valorDestaConta > valorOutraConta){
            return this; 
        }
        
        else {
            return outraConta;
        }
        
    }
    
    @Override //Este método traz o resumo da conta.
    public String toString() { 
        double valorFinal = this.calcularValorConsumoConta();
        
        return "=============================\n" + "Conta de Energia\n" +
        "Mês: " + mesConta + "\n" + 
        "Consumo: " + consumoContaMensal + " kWh\n"+ 
        "Valor do consumo: R$ " + String.format("%.2f\n", valorFinal) +
        "=============================";
    }
}
