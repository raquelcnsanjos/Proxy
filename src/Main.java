public class Main {
    public static void main(String[] args) {

        Usuario userComum = new Usuario("João", "USER");
        Usuario admin = new Usuario("Maria", "ADMIN");

        // Proxy para usuário comum
        ServicoDados proxyUser = new ServicoDadosProxy(userComum);
        proxyUser.acessarDados(); // ❌ deve negar acesso

        System.out.println("----------");

        // Proxy para admin
        ServicoDados proxyAdmin = new ServicoDadosProxy(admin);
        proxyAdmin.acessarDados(); // ✅ deve permitir acesso
    }
}