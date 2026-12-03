public class Boleto implements Pagavel{
   private String nomeBenefCed, dadosPagSac, linha;
   private float valorBoleto;
   public Boleto(String nomeBenefCed, String dadosPagSac, String linha, float valorBoleto){
      if (nomeBenefCed == null)
         System.out.println("O campo nome do beneficiario/cedente nao pode estar vazio");
      else
         this.nomeBenefCed = nomeBenefCed;
      
      if (dadosPagSac == null)
         System.out.println("O campo dados do pagador nao pode estar vazio");
      else
         this.dadosPagSac = dadosPagSac;
         
      if (valorBoleto < 0)
         System.out.println("O valor do boleto nao pode ser negativo!");
      else
         this.valorBoleto = valorBoleto;
      }
      
      public void setLinha(){
         this.linha = linha;
      }
      
      public String get_nomeBenefCed(){
         return nomeBenefCed;
      }
         
      public String get_dadosPagSac(){
         return dadosPagSac;
      }
      
      public String get_linha(){
         return linha;
      }
      
      public float getValorBoleto(){
         return valorBoleto;
      }
      
      public double getPagamento(){
         return valorBoleto;
      }
      
      public void exibeDados(){
         System.out.println("Nome: "+ nomeBenefCed);
         System.out.println("Dados do pagador: "+ dadosPagSac);
         System.out.println("Obs: "+ get_linha());
         System.out.println("Valor: "+ valorBoleto); 
      }
}