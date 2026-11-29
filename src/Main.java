import arqflow.*;
import java.util.ArrayList;
import java.util.Scanner;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Escritorio escritorio = new Escritorio(new ArrayList<>(), new ArrayList<>());

        // Teste de Menu
        Cliente cliente1 = new Cliente("CLI001", "ANA", "ana@email.com", "83 99999-8888");
        Cliente cliente2 = new Cliente("CLI002", "EVANDRO", "evandro@email.com", "83 98866-5544");
        escritorio.cadastrarClientes(cliente1);
        escritorio.cadastrarClientes(cliente2);

        Projeto projetoCasa = new ProjetoResidencial("RES001", "CASA ACBS", cliente1, 160, ComplexidadeProjeto.MEDIA);
        Projeto projetoCross = new ProjetoComercial("COM001", "CROSSFIT", cliente2, 320, ComplexidadeProjeto.ALTA);
        escritorio.cadastrarProjeto(projetoCasa);
        escritorio.cadastrarProjeto(projetoCross);

        ArrayList<Contrato> contratos = new ArrayList<>();

        int opcao;

        do {
            System.out.println("\n========= ARQFLOW =========");
            System.out.println("1 - Listar clientes");
            System.out.println("2 - Consultar clientes");
            System.out.println("3 - Listar projetos");
            System.out.println("4 - Consultar projeto");
            System.out.println("5 - Relatório de honorários");
            System.out.println("6 - Cadastrar cliente");
            System.out.println("7 - Cadastrar projeto");
            System.out.println("8 - Atualizar cliente");
            System.out.println("9 - Atualizar projeto");
            System.out.println("10 - Desativar cliente");
            System.out.println("11 - Gerenciar andamento do projeto");
            System.out.println("12 - Gerenciar contrato e parcelas");
            System.out.println("13 - Gerenciar pagamentos");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opcao: ");

            String entrada = scanner.nextLine();

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Digite um número válido!");
                opcao = -1;
                continue;
            }
            switch (opcao) {
                case 1: escritorio.listarClientes(); break;
                case 2:
                    System.out.println("Código do cliente: ");
                    String codigoCliente = scanner.nextLine().trim().toUpperCase();

                    Cliente clienteEncontrado = escritorio.buscarCliente(codigoCliente);

                    if (clienteEncontrado != null) {
                        clienteEncontrado.exibirResumo();
                    } else {
                        System.out.println("Cliente não encontrado!");
                    }
                    break;
                case 3: escritorio.relatorioProjetos(); break;
                case 4:
                    System.out.println("Código do projeto: ");
                    String codigoProjeto = scanner.nextLine().trim().toUpperCase();

                    Projeto projetoEncontrado = escritorio.buscarProjeto(codigoProjeto);

                    if (projetoEncontrado != null) {
                        projetoEncontrado.exibirResumo();
                    } else {
                        System.out.println("Projeto não encontrado!");
                    }
                    break;
                case 5: escritorio.relatorioFinanceiro(); break;
                case 6: System.out.println("===== CADASTRAR CLIENTE =====");
                    System.out.println("CÓDIGO DO CLIENTE: ");
                    String codigoNovoCliente = scanner.nextLine().trim().toUpperCase();
                    if (escritorio.buscarCliente(codigoNovoCliente) != null) {
                        System.out.println("Código do cliente já usado!");
                        break;
                    }

                    System.out.println("NOME DO CLIENTE: ");
                    String nome = scanner.nextLine().trim().toUpperCase();
                    System.out.println("EMAIL: ");
                    String email = scanner.nextLine().trim().toUpperCase();
                    System.out.println("TELEFONE: ");
                    String telefone = scanner.nextLine().trim().toUpperCase();

                    try {
                        Cliente novoCliente = new Cliente(codigoNovoCliente, nome, email, telefone);

                        if (escritorio.cadastrarClientes(novoCliente)) {
                            System.out.println("Cliente cadastrado com sucesso!");
                        } else {
                            System.out.println("Não foi possível cadastrar o cliente!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                break;
                case 7: {
                    System.out.println("===== CADASTRAR PROJETO =====");
                    System.out.println("CÓDIGO DO CLIENTE: ");
                    String codigoClienteProjeto = scanner.nextLine().trim().toUpperCase();
                    Cliente clienteProjeto = escritorio.buscarCliente(codigoClienteProjeto);

                    if (clienteProjeto == null || !clienteProjeto.isAtivo()) {
                        System.out.println("Cliente não encontrado ou inativo!");
                        break;
                    }
                    System.out.println("CÓDIGO DO PROJETO: ");
                    String codigoNovoProjeto = scanner.nextLine().trim().toUpperCase();
                    if (escritorio.buscarProjeto(codigoNovoProjeto) != null) {
                        System.out.println("Código do projeto já usado!");
                        break;
                    }

                    System.out.println("NOME DO PROJETO: ");
                    String nomeProjeto = scanner.nextLine().trim().toUpperCase();
                    try {
                        System.out.println("ÁREA EM M²: ");
                        double area = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                        System.out.println("COMPLEXIDADE (BAIXA/MEDIA/ALTA): ");
                        ComplexidadeProjeto complexidade = ComplexidadeProjeto.valueOf(scanner.nextLine().trim().toUpperCase());
                        System.out.println("1 - RESIDENCIAL");
                        System.out.println("2 - COMERCIAL");
                        System.out.println("TIPO DO PROJETO: ");
                        String tipo = scanner.nextLine().trim().toUpperCase();

                        Projeto novoProjeto;

                        if (tipo.equals("1")) {
                            novoProjeto = new ProjetoResidencial(codigoNovoProjeto, nomeProjeto, clienteProjeto, area, complexidade);
                        } else if (tipo.equals("2")) {
                            novoProjeto = new ProjetoComercial(codigoNovoProjeto, nomeProjeto, clienteProjeto, area, complexidade);
                        } else {
                            System.out.println("Tipo de projeto inválido");
                            break;
                        }

                        if (escritorio.cadastrarProjeto(novoProjeto)) {
                            System.out.println("Projeto cadastrado com sucesso!");
                            novoProjeto.exibirResumo();
                        } else {
                            System.out.println("Não foi possível cadastrar o projeto!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Dados inválidos: " + e.getMessage());
                    }
                    break;
                }
                case 8: {
                    System.out.println("===== ATUALIZAR CLIENTE =====");
                    System.out.println("CÓDIGO DO CLIENTE: ");
                    String codigo = scanner.nextLine().trim().toUpperCase();
                    Cliente cliente = escritorio.buscarCliente(codigo);

                    if (cliente == null || !cliente.isAtivo()) {
                        System.out.println("Cliente não encontrado ou inativo!");
                        break;
                    }
                    System.out.println("NOVO E-MAIL: ");
                    String novoEmail = scanner.nextLine().trim().toUpperCase();
                    System.out.println("NOVO TELEFONE: ");
                    String novoTelefone = scanner.nextLine().trim();
                    if (cliente.atualizarContato(novoEmail, novoTelefone)) {
                        System.out.println("Cliente atualizado com sucesso!");
                        cliente.exibirResumo();
                    } else {
                        System.out.println("Não foi possível atualizar o cliente!");
                    }
                    break;
                }
                case 9: {
                    System.out.println("===== ATUALIZAR PROJETO =====");
                    System.out.println("CÓDIGO DO PROJETO: ");
                    String codigo = scanner.nextLine().trim().toUpperCase();
                    Projeto projeto = escritorio.buscarProjeto(codigo);

                    if (projeto == null) {
                        System.out.println("Projeto não encontrado!");
                        break;
                    }
                    System.out.println("NOVO NOME: ");
                    String novoNome = scanner.nextLine().trim().toUpperCase();
                    try {
                        System.out.println("NOVA ÁREA (EM M²): ");
                        double area = Double.parseDouble(scanner.nextLine().trim().replace(",", "."));
                        if (projeto.atualizarDados(novoNome, area)) {
                            System.out.println("Projeto atualizado com sucesso!");
                            projeto.exibirResumo();
                        } else {
                            System.out.println("Atualização não permitida! Verifique os dados e o status!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Área inválida!");
                    }
                    break;
                }
                case 10: {
                    System.out.println("===== DESATIVAR CLIENTE =====");
                    System.out.println("CÓDIGO DO CLIENTE: ");
                    String codigo = scanner.nextLine().trim().toUpperCase();
                    if (escritorio.desativarCliente(codigo)) {
                        System.out.println("Cliente desativado com sucesso!");
                    } else {
                        System.out.println("Desativação não permitida! Verifique o cliente e seus projetos!");
                    }
                    break;
                }
                case 11: {
                    System.out.println("===== GERENCIAR PROJETO =====");
                    System.out.println("CÓDIGO DO PROJETO: ");
                    String codigoGerenciamento = scanner.nextLine().trim().toUpperCase();
                    Projeto projetoGerenciado = escritorio.buscarProjeto(codigoGerenciamento);

                    if (projetoGerenciado == null) {
                        System.out.println("Projeto não encontrado!"); break; }
                    System.out.println("PROJETO: " + projetoGerenciado.getNome());
                    System.out.println("STATUS ATUAL: " + projetoGerenciado.getStatus());

                    System.out.println("\nSELECIONE O NOVO STATUS: ");
                    System.out.println("1 - CONTRATADO");
                    System.out.println("2 - EM ANDAMENTO");
                    System.out.println("3 - CONCLUÍDO");
                    System.out.println("4 - CANCELADO");
                    System.out.println("5 - CONCLUIR ETAPA");
                    System.out.println("0 - VOLTAR");
                    System.out.print("Opção: ");
                    String opcaoStatus = scanner.nextLine().trim();
                    boolean sucesso = false;
                    switch (opcaoStatus) {
                        case "1": sucesso = projetoGerenciado.contratar(); break;
                        case "2": {
                            boolean possuiContrato = false;
                            for (Contrato contrato : contratos) {
                                if (contrato.getProjeto().getCodigo().equals(projetoGerenciado.getCodigo())) {
                                    possuiContrato = true;
                                    break;
                                }
                            }
                            if (!possuiContrato) {
                                System.out.println("Gere o contrato na opção 12 antes de iniciar!");
                            } else {
                                sucesso = projetoGerenciado.iniciar();
                            }
                            break;
                        }
                        case "3": sucesso = projetoGerenciado.concluir(); break;
                        case "4": sucesso = projetoGerenciado.cancelar(); break;
                        case "5":
                            projetoGerenciado.exibirEtapas();
                            System.out.println("\nQUAL ETAPA DESEJA CONCLUIR?");
                            System.out.println("1 - BRIEFING");
                            System.out.println("2 - ESTUDO PRELIMINAR");
                            System.out.println("3 - ANTEPROJETO");
                            System.out.println("4 - PROJETO EXECUTIVO");
                            System.out.print("OPÇÃO: ");
                            String opcaoEtapa = scanner.nextLine().trim();
                            TipoEtapa tipoEtapa = null;
                            switch (opcaoEtapa) {
                                case "1": tipoEtapa = TipoEtapa.BRIEFING; break;
                                case "2": tipoEtapa = TipoEtapa.ESTUDO_PRELIMINAR; break;
                                case "3": tipoEtapa = TipoEtapa.ANTEPROJETO; break;
                                case "4": tipoEtapa = TipoEtapa.PROJETO_EXECUTIVO; break;
                                default: System.out.println("Etapa inválida!");
                            }
                            if (tipoEtapa != null) { sucesso = projetoGerenciado.concluirEtapa(tipoEtapa); }
                            break;
                        case "0": break;
                        default: System.out.println("Opção inválida!"); break;
                    }

                    if (!opcaoStatus.equals("0") && !opcaoStatus.equals("5") && !opcaoStatus.equals("1") &&
                            !opcaoStatus.equals("2") && !opcaoStatus.equals("3") && !opcaoStatus.equals("4")) { break; }

                    if (opcaoStatus.equals("0")) { break; }

                    if (sucesso) {
                        System.out.println("Operação realizada com sucesso!");
                    } else {
                        System.out.println("Operação não permitida!");
                    }

                    System.out.println("STATUS ATUAL: " + projetoGerenciado.getStatus());
                    break;
                }
                case 12: {
                    System.out.println("===== GERAR CONTRATO =====");
                    System.out.print("CÓDIGO DO PROJETO: ");
                    String codigoContrato = scanner.nextLine().trim().toUpperCase();
                    Projeto projetoContrato = escritorio.buscarProjeto(codigoContrato);

                    if (projetoContrato == null) {
                        System.out.println("Projeto não encontrado!");
                        break;
                    }
                    if (projetoContrato.getStatus() != StatusProjeto.CONTRATADO) {
                        System.out.println("O projeto precisa estar CONTRATADO!");
                        break;
                    }

                    // Impedir dois contratos para o mesmo projeto
                    boolean contratoExistente = false;
                    for (Contrato contrato : contratos) {
                        if (contrato.getProjeto().getCodigo().equals(codigoContrato)) {
                            contratoExistente = true;
                            break;
                        }
                    }
                    if (contratoExistente) {
                        System.out.println("Este projeto já possui contrato!");
                        break;
                    }

                    double valor = projetoContrato.calcularHonorarios();
                    System.out.println("PROJETO: " + projetoContrato.getNome());
                    System.out.printf("HONORÁRIOS: R$ %.2f%n", valor);
                    System.out.println("FORMA DE PAGAMENTO:");
                    System.out.println("1 - À VISTA");
                    System.out.println("2 - PARCELADO");
                    System.out.print("OPÇÃO: ");
                    String modalidade = scanner.nextLine().trim();
                    try {
                        PlanoCobranca plano;
                        if (modalidade.equals("1")) {
                            plano = new CobrancaAVista();
                        } else if (modalidade.equals("2")) {
                            System.out.print("QUANTIDADE DE PARCELAS: ");
                            int quantidade = Integer.parseInt(scanner.nextLine().trim());
                            plano = new CobrancaParcelada(quantidade);
                        } else {
                            System.out.println("Forma de pagamento inválida!");
                            break;
                        }
                        System.out.print("PRIMEIRO VENCIMENTO (AAAA-MM-DD): ");
                        LocalDate vencimento = LocalDate.parse(scanner.nextLine().trim());
                        ArrayList<Parcela> parcelas = plano.gerarParcelas(valor, vencimento);
                        Contrato novoContrato = new Contrato(valor, contratos.size() + 1, LocalDate.now(), parcelas, projetoContrato);
                        contratos.add(novoContrato);
                        System.out.println("Contrato gerado com sucesso!");
                        System.out.println("Número: " + novoContrato.getNumero());
                        for (Parcela parcela : novoContrato.getParcela()) {
                            System.out.printf("Parcela %d - R$ %.2f - Vencimento: %s%n", parcela.getNumero(),
                                    parcela.getValor(), parcela.getVencimento());
                        }
                    } catch (DateTimeParseException e) {
                        System.out.println("Data inválida! Use AAAA-MM-DD.");
                    } catch (IllegalArgumentException e) {
                        System.out.println("Erro: " + e.getMessage());
                    }
                    break;
                }
                case 13: {
                    System.out.println("===== GERENCIAR PAGAMENTOS =====");
                    try {
                        System.out.print("NÚMERO DO CONTRATO: ");
                        int numeroContrato = Integer.parseInt(scanner.nextLine().trim());
                        Contrato contratoEncontrado = null;

                        // Buscar o contrato
                        for (Contrato contrato : contratos) {
                            if (contrato.getNumero() == numeroContrato) {
                                contratoEncontrado = contrato;
                                break;
                            }
                        }
                        if (contratoEncontrado == null) {
                            System.out.println("Contrato não encontrado!");
                            break;
                        }
                        System.out.println("PROJETO: " + contratoEncontrado.getProjeto().getNome());
                        System.out.println("===== PARCELAS DO CONTRATO =====");

                        // Mostrar todas as parcelas
                        for (Parcela parcela : contratoEncontrado.getParcela()) {
                            System.out.printf("Parcela %d | R$ %.2f | Vencimento: %s | %s%n", parcela.getNumero(),
                                    parcela.getValor(), parcela.getVencimento(), parcela.getSituacao(LocalDate.now()));
                        }

                        // Mostrar situação financeira
                        System.out.printf("Total recebido: R$ %.2f%n", contratoEncontrado.totalRecebido());
                        System.out.printf("Saldo pendente: R$ %.2f%n", contratoEncontrado.saldoPendente());
                        System.out.print("Número da parcela para pagamento (0 para voltar): ");
                        int numeroParcela = Integer.parseInt(scanner.nextLine().trim());
                        if (numeroParcela == 0) {
                            break;
                        }
                        System.out.print("Data do pagamento (AAAA-MM-DD): ");
                        LocalDate dataPagamento = LocalDate.parse(scanner.nextLine().trim());
                        boolean pagamentoRealizado = contratoEncontrado.registrarPagamento(numeroParcela, dataPagamento);
                        if (pagamentoRealizado) {
                            System.out.println("Pagamento registrado com sucesso!");
                        } else {
                            System.out.println("Pagamento não realizado! Verifique a parcela.");
                        }

                        // Atualizar valores após tentativa de pagamento
                        System.out.printf("Total recebido: R$ %.2f%n", contratoEncontrado.totalRecebido());
                        System.out.printf("Saldo pendente: R$ %.2f%n", contratoEncontrado.saldoPendente());
                    } catch (NumberFormatException e) {
                        System.out.println("Digite um número válido!");
                    } catch (DateTimeParseException e) {
                        System.out.println("Data inválida! Use AAAA-MM-DD.");
                    }
                    break;
                }
                case 0:
                    System.out.println("Encerrando o ArqFlow!"); break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
        scanner.close();
    }
}