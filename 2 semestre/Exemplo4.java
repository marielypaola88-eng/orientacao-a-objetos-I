public class Exemplo4 {
    public static void main(String args[]) {
        String cliente = "Mariely";
        String cliente2 = "Paola";

        Pet pet1 = new Pet(); // instancia um objeto da classe Pet
        pet1.especie = "gato";
        pet1.nome = "Mimo";
        pet1.idade = 1;
        
         
        exibirMensagem(cliente, pet1);

        Pet pet2 = new Pet(); 
        pet2.especie = "coelho";
        pet2.nome = "pernalonga";
        pet2.idade = 3;

        exibirMensagem(cliente2, pet2);

    }

   public static void exibirMensagem(String cliente2, Pet p){
     System.out.println("O nome do cliente é: " + cliente2
         + ", e possui um pet chamado " + p.nome
         + " que é " + p.especie + " e tem "
         + p.idade + " anos.");


   }

}
