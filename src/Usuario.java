// Classe auxiliar representando o usuário do sistema
public class Usuario {
    private String nome;
    private String perfil; // Ex: "ADMIN" ou "USER"

    public Usuario(String nome, String perfil) {
        this.nome = nome;
        this.perfil = perfil;
    }

    public String getNome() {
        return nome;
    }

    public String getPerfil() {
        return perfil;
    }
}
