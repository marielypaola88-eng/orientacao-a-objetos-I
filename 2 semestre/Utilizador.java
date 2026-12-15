public class Utilizador {
    public static void main(String[] args) {
        System.out.println("[Relogio de pulso]");
        RelogioDePulso rp = new RelogioDePulso();
        System.out.println(rp.getHoras());
        System.out.println(rp.iniciarCronometro());

        System.out.println("[Radio Relogio]");
        RadioRelogio rr = new RadioRelogio();
        System.out.println(rr.ligar());
        System.out.println(rr.trocarEstacao(101.9f));
        System.out.println(rr.desligar());
        System.out.println(rr.getHoras());

        //Por padrao nao se pode instanciar uma interface
        //a menos que se faca na hora uma implementacao
        //dos metodos
        //Recursos de uso mais restrito
        
        RelogioInterface r = new RelogioInterface() {
            public String getHoras(){
                return "um horario qualquer...";

            }
        };
        System.out.println(r.getHoras());
    }
}
