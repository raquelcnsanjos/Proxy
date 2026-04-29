// Proxy (controla o acesso ao objeto real)
public class ServicoDadosProxy implements ServicoDados {

    private ServicoDadosReal servicoReal;
    private Usuario usuario;

    public ServicoDadosProxy(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void acessarDados() {

        // Controle de acesso
        if (!usuario.getPerfil().equals("ADMIN")) {
            System.out.println("Acesso negado para o usuário: " + usuario.getNome());
            return;
        }

        // Lazy initialization (cria só quando necessário)
        if (servicoReal == null) {
            servicoReal = new ServicoDadosReal();
        }

        // Delega a chamada para o objeto real
        servicoReal.acessarDados();
    }
}
