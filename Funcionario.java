public abstract class Funcionario implements Pagavel{
   int matricula;
   String nome, cargo;
   
   public Funcionario(int matricula, String nome, String cargo){
      this.matricula = matricula;
      this.nome = nome;
      setCargo(cargo);
   }
   
   public void setCargo(String cargo){
      this.cargo = cargo;
   }
   
   public String getCargo(){
      return this.cargo;
   }
   
   public void exibeFuncionario(){
      System.out.println("Nome: "+ nome);
      System.out.println("Cargo: "+ cargo);
      System.out.println("Numero da matricula: "+ matricula);
   }
   
   public abstract double getPagamento();
}