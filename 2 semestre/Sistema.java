public class Sistema {
    public static void main(String[] args){ 
    Sistema s = new Sistema();
    s.finalizarVenda(new Pix(), 80.0f);
    s.finalizarVenda(new Cartao(), 80.0f);
    s.finalizarVenda(new Boleto(), 80.0f);
}
   // public void finalizarVenda(Pix p){
    //    p.pagar(100.0f);
   // }
   // public void finalizarVenda(Cartao c){
    //    c.pagar(100.0f);
//}
    //Polimorfismo com interfaces:
    // o metodo finalizarVenda aceita objeto de qualquer classe
    //que implemente a interface Pagamento
    public void finalizarVenda(Pagamento p, float valor){
        p.pagar(100.0f);
}
}