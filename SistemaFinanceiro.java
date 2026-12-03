import java.util.Scanner;
public class SistemaFinanceiro{
   public static void main(String args[]){
      int qtdItens, matricula, qtdHoras;
      double salarioMensal, precoItens, vlrHora;
      String tipo, nome, cargo, dados, linha, contrato;
      Pagavel p;
      float boleto;
      Scanner sInput = new Scanner(System.in);
      Scanner nInput = new Scanner(System.in);
      System.out.println("Tipo de pagamento? (f - fatura/ s - salario/ b - boleto)");
      tipo = sInput.nextLine();
      
      if(tipo.equalsIgnoreCase("f")){
         System.out.println("Quantidade de itens: ");
         qtdItens = nInput.nextInt();
         System.out.println("Preco por item: ");
         precoItens = nInput.nextDouble();
         p = new Fatura(qtdItens, precoItens);
      }
      else if(tipo.equalsIgnoreCase("s")){
         System.out.println("Tipo de contrato (a - assalariado/ h - horista)");
         contrato = sInput.nextLine();
         if (contrato.equalsIgnoreCase("a")){
            System.out.println("Matricula: ");
            matricula = nInput.nextInt();
            System.out.println("Nome: ");
            nome = sInput.nextLine();
            System.out.println("Cargo: ");
            cargo = sInput.nextLine();
            System.out.println("Salario: ");
            salarioMensal = nInput.nextDouble();
            p = new FuncionarioAssalariado(matricula, nome, cargo, salarioMensal);
            Funcionario f = new FuncionarioAssalariado(matricula, nome, cargo, salarioMensal);
            f.exibeFuncionario();
            System.out.println("Salario: R$ "+ p.getPagamento());
         }
         else if (contrato.equalsIgnoreCase("h")){
            System.out.println("Matricula: ");
            matricula = nInput.nextInt();
            System.out.println("Nome: ");
            nome = sInput.nextLine();
            System.out.println("Cargo: ");
            cargo = sInput.nextLine();
            System.out.println("Horas trabalhadas: ");
            qtdHoras = nInput.nextInt();
            System.out.println("Valor da hora: ");
            vlrHora = nInput.nextDouble();
            p = new FuncionarioHorista(matricula, nome, cargo, vlrHora, qtdHoras);
            Funcionario f = new FuncionarioHorista(matricula, nome, cargo, vlrHora, qtdHoras);
            f.exibeFuncionario();
            System.out.println("Salario: R$ "+ p.getPagamento());
         }
         else{
            System.out.println("Tipo de contrato invalido");
            return;
         }
      }
      else if(tipo.equalsIgnoreCase("b")){
         System.out.println("Nome do beneficiario/cedente: ");
         nome = sInput.nextLine();
         System.out.println("Dados do pagador: ");
         dados = sInput.nextLine();
         System.out.println("Valor do boleto: ");
         boleto = nInput.nextFloat();
         System.out.println("Obs: ");
         linha = sInput.nextLine();
         p = new Boleto(nome, dados, linha, boleto);
         Boleto b = new Boleto(nome, dados, linha, boleto);
         b.exibeDados(); 
      }
      else{
         System.out.println("Tipo de pagamento nao identificado!");
         return;
      }
      
   }
}