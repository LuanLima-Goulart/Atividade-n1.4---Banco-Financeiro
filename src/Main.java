public class Main {
    public static void main(String[] args){
        BancoFinanceiro Maria = new BancoFinanceiro("Maria Helena Welk", 13032007,"830.550.832-91", "Garibaldi");
                Maria.depositoDinheiro();
                Maria.status();
                Maria.sacarDinheiro();
                Maria.status();
    }
}