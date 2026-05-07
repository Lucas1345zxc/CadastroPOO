import java.util.Scanner;
import model.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        PessoaFisicaRepo repoPF = new PessoaFisicaRepo();
        PessoaJuridicaRepo repoPJ = new PessoaJuridicaRepo();

        int opcao = -1;

        while (opcao != 0) {

            System.out.println("=================================");
            System.out.println("1 - Incluir Pessoa");
            System.out.println("2 - Alterar Pessoa");
            System.out.println("3 - Excluir Pessoa");
            System.out.println("4 - Buscar pelo Id");
            System.out.println("5 - Exibir Todos");
            System.out.println("6 - Persistir Dados");
            System.out.println("7 - Recuperar Dados");
            System.out.println("0 - Finalizar Programa");
            System.out.println("=================================");

            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {

                case 1:

                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    String tipo = sc.nextLine();

                    if (tipo.equalsIgnoreCase("F")) {

                        System.out.print("Digite o id da pessoa: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("CPF: ");
                        String cpf = sc.nextLine();

                        System.out.print("Idade: ");
                        int idade = sc.nextInt();
                        sc.nextLine();

                        repoPF.inserir(new PessoaFisica(id, nome, cpf, idade));

                        System.out.println("Pessoa Fisica inserida!");

                    } else {

                        System.out.print("Digite o id da pessoa: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.println("Insira os dados...");
                        System.out.print("Nome: ");
                        String nome = sc.nextLine();

                        System.out.print("CNPJ: ");
                        String cnpj = sc.nextLine();

                        repoPJ.inserir(new PessoaJuridica(id, nome, cnpj));

                        System.out.println("Pessoa Juridica inserida!");
                    }

                    break;

                case 2:

                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    tipo = sc.nextLine();

                    System.out.print("Digite o ID: ");
                    int idAlt = sc.nextInt();
                    sc.nextLine();

                    if (tipo.equalsIgnoreCase("F")) {

                        PessoaFisica pf = repoPF.obter(idAlt);

                        if (pf != null) {

                            System.out.println("Dados atuais:");
                            pf.exibir();

                            System.out.print("Novo nome: ");
                            String nome = sc.nextLine();

                            System.out.print("Novo CPF: ");
                            String cpf = sc.nextLine();

                            System.out.print("Nova idade: ");
                            int idade = sc.nextInt();
                            sc.nextLine();

                            repoPF.alterar(new PessoaFisica(idAlt, nome, cpf, idade));

                            System.out.println("Pessoa alterada!");

                        } else {
                            System.out.println("Pessoa nao encontrada!");
                        }

                    } else {

                        PessoaJuridica pj = repoPJ.obter(idAlt);

                        if (pj != null) {

                            System.out.println("Dados atuais:");
                            pj.exibir();

                            System.out.print("Novo nome: ");
                            String nome = sc.nextLine();

                            System.out.print("Novo CNPJ: ");
                            String cnpj = sc.nextLine();

                            repoPJ.alterar(new PessoaJuridica(idAlt, nome, cnpj));

                            System.out.println("Pessoa alterada!");

                        } else {
                            System.out.println("Pessoa nao encontrada!");
                        }
                    }

                    break;

                case 3:

                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    tipo = sc.nextLine();

                    System.out.print("Digite o ID: ");
                    int idExc = sc.nextInt();
                    sc.nextLine();

                    if (tipo.equalsIgnoreCase("F")) {
                        repoPF.excluir(idExc);
                    } else {
                        repoPJ.excluir(idExc);
                    }

                    System.out.println("Pessoa excluida!");

                    break;

                case 4:

                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    tipo = sc.nextLine();

                    System.out.print("Digite o ID: ");
                    int idBusca = sc.nextInt();
                    sc.nextLine();

                    if (tipo.equalsIgnoreCase("F")) {

                        PessoaFisica pf = repoPF.obter(idBusca);

                        if (pf != null) {
                            pf.exibir();
                        } else {
                            System.out.println("Pessoa nao encontrada!");
                        }

                    } else {

                        PessoaJuridica pj = repoPJ.obter(idBusca);

                        if (pj != null) {
                            pj.exibir();
                        } else {
                            System.out.println("Pessoa nao encontrada!");
                        }
                    }

                    break;

                case 5:

                    System.out.println("F - Pessoa Fisica | J - Pessoa Juridica");
                    tipo = sc.nextLine();

                    if (tipo.equalsIgnoreCase("F")) {

                        for (PessoaFisica p : repoPF.obterTodos()) {
                            p.exibir();
                            System.out.println("-------------------");
                        }

                    } else {

                        for (PessoaJuridica p : repoPJ.obterTodos()) {
                            p.exibir();
                            System.out.println("-------------------");
                        }
                    }

                    break;

                case 6:

                    System.out.print("Digite o prefixo do arquivo: ");
                    String prefixo = sc.nextLine();

                    try {

                        repoPF.persistir(prefixo + ".fisica.bin");
                        repoPJ.persistir(prefixo + ".juridica.bin");

                        System.out.println("Dados persistidos!");

                    } catch (Exception e) {

                        System.out.println("Erro ao salvar os dados!");
                    }

                    break;

                case 7:

                    System.out.print("Digite o prefixo do arquivo: ");
                    prefixo = sc.nextLine();

                    try {

                        repoPF.recuperar(prefixo + ".fisica.bin");
                        repoPJ.recuperar(prefixo + ".juridica.bin");

                        System.out.println("Dados recuperados!");

                    } catch (Exception e) {

                        System.out.println("Erro ao recuperar os dados!");
                    }

                    break;

                case 0:

                    System.out.println("Encerrando...");
                    break;

                default:

                    System.out.println("Opcao invalida!");
            }
        }

        sc.close();
    }
}