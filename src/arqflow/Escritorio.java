package arqflow;

import java.util.ArrayList;

public class Escritorio {
    private ArrayList<Projeto> projetos;
    private ArrayList<Cliente> clientes;

    public Escritorio(ArrayList<Projeto> projetos, ArrayList<Cliente> clientes) {
        if (projetos == null || clientes == null) {
            throw new IllegalArgumentException("Listas inválidas!");
        }
        this.projetos = new ArrayList<>(projetos);
        this.clientes = new ArrayList<>(clientes);
    }

    public ArrayList<Projeto> getProjetos() {
        return new ArrayList<>(projetos);
    }

    public void setProjetos(ArrayList<Projeto> projetos) {
        if (projetos == null) {
            throw new IllegalArgumentException("Lista de projetos inválida!");
        }
        this.projetos = new ArrayList<>(projetos);
    }

    public ArrayList<Cliente> getClientes() {
        return new ArrayList<>(clientes);
    }

    public void setClientes(ArrayList<Cliente> clientes) {
        if (clientes == null) {
            throw new IllegalArgumentException("Lista de clientes inválida!");
        }
        this.clientes = new ArrayList<>(clientes);
    }

    public boolean cadastrarClientes(Cliente cliente){
        if (cliente == null){
            return false;
        }
        for (Cliente c : clientes){
            if (c.getCodigo().equals(cliente.getCodigo())){
                return false;
            }
        }
        clientes.add(cliente);
        return true;
    }

    public Cliente buscarCliente(String codigo){
        if (codigo == null || codigo.isBlank()){
            return null;
        }
        for (Cliente cliente : clientes){
            if (cliente.getCodigo().equals(codigo)){
                return cliente;
            }
        }
        return null;
        //O metodo percorre a lista de clientes e compara cada código com aquele informado.
        //Quando encontra um cliente, retorna o próprio objeto. Se não encontrar, retorna null
    }

    public void listarClientes(){
        if (clientes == null || clientes.isEmpty()){
            System.out.println("Nenhum cliente cadastrado!");
            return;
        }
        System.out.println("========= CLIENTES CADASTRADOS =========");
        for (Cliente cliente : clientes){
            System.out.println(cliente.getCodigo() + " - " + cliente.getNome());
        }
    }

    public boolean desativarCliente(String codigo){
        Cliente cliente = buscarCliente(codigo);
        if (cliente == null || !cliente.isAtivo()){
            return false;
        }
        for (Projeto projeto : projetos){
            if (projeto.getCliente().getCodigo().equals(codigo)) {
                if (projeto.getStatus() != StatusProjeto.CONCLUIDO && projeto.getStatus() != StatusProjeto.CANCELADO){
                    return false;
                }
            }
        }
        return cliente.desativar();
    }

    public boolean cadastrarProjeto(Projeto projeto){
        if (projeto == null){
            return false;
        }
        boolean clientesCadastrados = false;
        for (Cliente c: clientes){
            if (c.getCodigo().equals(projeto.getCliente().getCodigo()) && c.isAtivo()){
                clientesCadastrados = true;
                break;
            }
        }
        if (!clientesCadastrados){
            return false;
        }
        for (Projeto p: projetos){
            if (p.getCodigo().equals(projeto.getCodigo())){
                return false;
            }
        }
        projetos.add(projeto);
        return true;
    }

    public void relatorioProjetos(){
        if (projetos.isEmpty()){
            System.out.println("Nenhum projeto cadastrado!");
            return;
        }
        for (Projeto p: projetos){
            p.exibirResumo();
        }
    }

    public Projeto buscarProjeto(String codigo){
        if (codigo == null || codigo.isBlank()){
            return null;
        }
        for (Projeto projeto: projetos){
            if (projeto.getCodigo().equals(codigo)) {
                return projeto;
            }
        }
        return null;
    }

    public void relatorioFinanceiro(){
      double totalHonorarios = 0;
      for (Projeto p: projetos){
          System.out.printf("%s (%s): R$ %.2f%n", p.getNome(), p.getTipoProjeto(), p.calcularHonorarios());
          totalHonorarios += p.calcularHonorarios();
      }
      System.out.printf("Total de honorários: R$ %.2f%n", totalHonorarios);
    }
}