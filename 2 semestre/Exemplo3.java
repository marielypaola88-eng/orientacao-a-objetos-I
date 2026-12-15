public class Exemplo3 {
    public static void main(String args[]) {
        String cliente = "Mariely";

        Pet pet1 = new Pet(); // instancia um objeto da classe Pet
        pet1.especie = "gato";
        pet1.nome = "Mimo";
        pet1.idade = 1;
        
        System.out.println("O nome do cliente é: " + cliente
         + ", e possui um pet chamado " + pet1.nome
         + " que é " + pet1.especie + " e tem "
         + pet1.idade + " anos.");
    }
}
