import java.util.Scanner;
public class InnerContaTerminal {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ContaTerminal conta = new ContaTerminal();
        System.out.println("Vamos criar sua conta");
        System.out.println("Digite o número da conta");
        conta.setNumeroConta(scan.nextInt());
        System.out.println("Digite o número da agencia");
        conta.setAgencia(scan.next());
        System.out.println("Digite o seu nome");
        conta.setName(scan.next());
        System.out.println("Digite o saldo");
        conta.setSaldo(scan.nextDouble());

        System.out.printf("Olá %s, obrigado por criar uma conta em nosso banco, sua agência é %s, conta %d e seu saldo %f já está disponível para saque", conta.getNome(),conta.getAgencia(),conta.getNumeroConta(),conta.getSaldo());

        scan.close();

    }
    
}


class ContaTerminal {
    private int numeroConta;
    private String agencia;
    private String nome;
    private double saldo;

    public void setNumeroConta(int numeroConta)
    {
        this.numeroConta = numeroConta;
    }

    public void setAgencia(String agencia)
    {
        this.agencia = agencia;
    }

    public void setName(String nome)
    {
        this.nome = nome;
    }

    public void setSaldo(double saldo)
    {
        this.saldo = saldo;
    }

    public String getAgencia() {
        return agencia;
    }

    public String getNome() {
        return nome;
    }
    public int getNumeroConta() {
        return numeroConta;
    }

    public double getSaldo() {
        return saldo;
    }

}



