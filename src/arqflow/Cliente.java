package arqflow;

public class Cliente {
    private String codigo;
    private String nome;
    private String email;
    private String telefone;
    private boolean ativo;

    public Cliente(String codigo, String nome, String email, String telefone) {
        if (codigo == null || codigo.isBlank() ||
                nome == null || nome.isBlank() ||
                email == null || email.isBlank() ||
                telefone == null || telefone.isBlank()) {
            throw new IllegalArgumentException("Dados inválidos!");
        }
        this.codigo = codigo;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.ativo = true;
    }

    public String getCodigo() { return codigo; }

    public String getNome() { return nome; }

    public String getEmail() { return email; }

    public String getTelefone() { return telefone; }

    public boolean isAtivo() { return ativo; }

    boolean desativar() {
        if (!this.ativo) {
            return false;
        }
        this.ativo = false;
        return true;
    }

    public boolean atualizarContato (String email, String telefone) {
        if (email != null && !email.isBlank() && telefone != null && !telefone.isBlank()) {
                this.email = email;
                this.telefone = telefone;
                return true;
            } return false;
    }

    public void exibirResumo() {
        System.out.println("==================DADOS DE CLIENTE==================");
        System.out.println("CÓDIGO DO CLIENTE: " + this.codigo);
        System.out.println("CLIENTE: " + this.nome);
        System.out.println("EMAIL: " + this.email);
        System.out.println("TELEFONE: " + this.telefone);
        System.out.println("STATUS: " + this.ativo);
        System.out.println("====================================================");
    }
}
