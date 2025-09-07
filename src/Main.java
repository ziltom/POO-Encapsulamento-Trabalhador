public class Main {
    public static void main(String[] args) {
         Trabalhador t = new Trabalhador("João", "Silva", (float)1500.88);
         Trabalhador t2 = new Trabalhador("Patricia", "Souza", (float)4500.95);

         t.forneceAumento();
         t2.forneceAumento();
         System.out.println(t);
         System.out.println(t2);
    }
}
