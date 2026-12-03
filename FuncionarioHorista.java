public class FuncionarioHorista extends Funcionario{
   private double vlrHora;
   private int qtdHrsTrabalhadas;
   public FuncionarioHorista(int matricula, String nome, String cargo, double vlrHora, int qtdHrsTrabalhadas){
      super(matricula, nome, cargo);
      setVlrHora(vlrHora);
      set_qtdHrsTrabalhadas(qtdHrsTrabalhadas); 
   }
   
   public void set_qtdHrsTrabalhadas(int qtdHrsTrabalhadas){
      if(qtdHrsTrabalhadas < 0)
         System.out.println("Quantidade de horas nao pode ser negativa");
      else
         this.qtdHrsTrabalhadas = qtdHrsTrabalhadas;
   }
   
   public void setVlrHora(double vlrHora){
      if(vlrHora < 0)
         System.out.println("O valor da hora nao pode ser negativo");
      else
         this.vlrHora = vlrHora;
   }
   
   public double getPagamento(){
      return vlrHora * qtdHrsTrabalhadas;
   }
   
   public void exibeFuncionario(){
      super.exibeFuncionario();
      System.out.println("Valor da hora trabalhada: "+ vlrHora);
      System.out.println("Horas trabalhadas por dia: "+ qtdHrsTrabalhadas);
   }
}