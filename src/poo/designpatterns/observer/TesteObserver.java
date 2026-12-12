package poo.designpatterns.observer;

public class TesteObserver {
    public static void main(String[] args){

        CanalNotificacao canalNotificacao = new CanalNotificacao();
        Usuario usuario = new Usuario("Alonso");
        Usuario usuario2 = new Usuario("Favero");

        canalNotificacao.inscrever(usuario);
        canalNotificacao.inscrever(usuario2);
        canalNotificacao.notificar("Novo aviso no canal");
    }
}
