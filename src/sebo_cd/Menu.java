package sebo_cd;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;


import sebo_cd.controller.ProdutoController;
import sebo_cd.model.CD;
import sebo_cd.model.Produto;
import sebo_cd.util.Sobre;

public class Menu {

		private static final Scanner leia = new Scanner(System.in);
		private static final ProdutoController produtoController = new ProdutoController();

		public static void main(String[] args) {

			int opcao;

			criarProdutosTeste();
			
			while (true) {

				System.out.println("*****************************************************");
				System.out.println("                                                     ");
				System.out.println("                Sebo da boa Música                   ");
				System.out.println("                                                     ");
				System.out.println("*****************************************************");
				System.out.println("                                                     ");
				System.out.println("            1 - Cadastrar Novo CD                    ");
				System.out.println("            2 - Listar todos os CDs                  ");
				System.out.println("            3 - Buscar CD por ID                     ");
				System.out.println("            4 - Buscar CD por Gênero                 ");
				System.out.println("            5 - Buscar CD por Estado                 ");
				System.out.println("            6 - Atualizar dados de um CD             ");
				System.out.println("            7 - Deletar CD                           ");
				System.out.println("            0 - Sair                                 ");
				System.out.println("                                                     ");
				System.out.println("*****************************************************");
				System.out.println("Entre com a opção desejada:                          ");
				System.out.println("                                                     ");

			
				try {
					opcao = leia.nextInt();
					leia.nextLine();
				} catch(InputMismatchException e) {
					opcao = -1;
					System.out.println("\nDigite um número inteiro entre 0 e 7Voltou e não  ");
					leia.nextLine();
				}
				
				if (opcao == 0) {
					System.out.println("Sebo da boa música - Criando boas lembranças!");
					Sobre.sobre();
					leia.close();
					System.exit(0);
				}

				switch (opcao) {

				case 1:
					System.out.println("Cadastrar Novo CD");
					cadastrarProduto();
					keyPress();
					break;
				case 2:
					System.out.println("Todos os CDs cadastrados");
					listarProdutos();
					keyPress();
					break;
				case 3:
					System.out.println("Buscar CD por ID");
				    procurarProdutoPorId();
					keyPress();
					break;
				case 4:
					System.out.println("Buscar CD por Gênero");
					buscarPorGenero();
					keyPress();
					break;
				case 5:
					System.out.println("Buscar CD por Estado");
					buscarPorEstado();
					keyPress();
					break;
				case 6:
					System.out.println("Atualizar dados de um CD");
					atualizarProduto();
					keyPress();
					break;
				case 7:
					System.out.println("Deletar CD");
					deletarProduto();
					keyPress();
					break;
				default:
					System.out.println("Opção inválida!");
					keyPress();
					break;
				}

			}
		}
		
		public static void keyPress() {
			System.out.println("\n\nPressione Enter para continuar...");
			leia.nextLine();
		}
		
		public static void criarProdutosTeste() {
			produtoController.criarProduto(new CD (produtoController.gerarId(1, 2), "Jonas Brothers", "Lines, Vines and Trying Times", 1, 2));
			produtoController.criarProduto(new CD (produtoController.gerarId(2, 3), "Ellas", "Clássicos da Música Cristã", 2, 3));
			produtoController.criarProduto(new CD (produtoController.gerarId(3, 1), "Colbie Caillat", "Coco", 3, 1));
			produtoController.criarProduto(new CD (produtoController.gerarId(4, 1), "Never Shout Never", "What Is Love?", 4, 1));
			produtoController.criarProduto(new CD (produtoController.gerarId(5, 1), "Zion-t", "Eat", 5, 1));
			produtoController.criarProduto(new CD (produtoController.gerarId(6, 2), "Lady Antebellum", "Golden", 6, 2));
			produtoController.criarProduto(new CD (produtoController.gerarId(7, 3), "Palavra Cantada", "Canções Curiosas", 7, 3));
			produtoController.criarProduto(new CD (produtoController.gerarId(8, 3), "Cine", "Flashback", 8, 3));
		}
	 

		public static void listarProdutos() {
			produtoController.listarTodosOsProdutos();
		}

		public static void cadastrarProduto() {

			System.out.print("Informe o nome do Artista: ");
			String artista = leia.nextLine();
			System.out.print("Infome o nome do Álbum: ");
			String album = leia.nextLine();
			System.out.print("Digite o tipo do Gênero (1 - POP | 2 - GOSPEL | 3 - FOLK POP | 4 - INDIE FOLK"
					+ "| 5 - K-POP | 6 - COUNTRY | 7 - INFANTIL | 8 - NACIONAL): ");
			int genero = leia.nextInt();
			System.out.print("Digite o tipo do Estado do CD (1 - NOVO | 2 - SEMINOVO | 3 - USADO): ");
			int estado = leia.nextInt();
			leia.nextLine();
			produtoController.criarProduto(new CD(produtoController.gerarId(genero, estado), artista, album, genero, estado));
		}
		
		public static void procurarProdutoPorId() {
			
			System.out.print("Digite o ID do CD que deseja buscar: ");
			int id = leia.nextInt();
			leia.nextLine();
			
			produtoController.consultarProdutoPorId(id);
		}
		
		public static void deletarProduto() {
			
			System.out.print("Digite o ID do CD que deseja deletar: ");
			int id = leia.nextInt();
			leia.nextLine();
			
			Optional<Produto> produto = produtoController.buscarNaCollection(id);
			
			if (produto.isPresent()) {
				
				//confirmação de exclusão
				
				System.out.printf("\nTem certeza que você deseja excluir o CD de ID (%d) (S/N)?", id);
				String confirmacao = leia.nextLine();
				
				if(confirmacao.equalsIgnoreCase("S"))
					produtoController.deletarProduto(id);
				else
					System.out.println("\nOperação Cancelada!");
					
			} else {
				System.out.printf("\nO CD de ID (%d) não foi encontrado!", id);
			}
			}
		
		public static void atualizarProduto() {
			
			System.out.print("Digite o ID do CD que deseja atualizar: ");
			int id = leia.nextInt();
			leia.nextLine();
			
			Optional<Produto> produto = produtoController.buscarNaCollection(id);;
			
			if (produto.isPresent()) {
				
				//Obtém os dados atuais do produto
				String artista = produto.get().getArtista();
				String album = produto.get().getAlbum();
				int genero = produto.get().getGenero();
				int estado = produto.get().getEstado();
					
				//Atualiza o artista ou mantém o valor atual
				System.out.printf("\nArtista atual: %s%nDigite o nome do Artista (Pressione ENTER para manter o valor atual)", artista);
				String entrada = leia.nextLine();
				artista = entrada.isEmpty() ? artista : (entrada);
				System.out.printf("Artista atual: %s%n", artista);
				
				//Atualiza o album ou mantém o atual
				System.out.printf("\nÁlbum atual: %s%nDigite o nome Álbum (Pressione ENTER para manter o valor atual)", album);
				entrada = leia.nextLine();
				
				album = entrada.isEmpty() ? album : (entrada);
				System.out.printf("Álbum atual: %s%n", album);
				
				
				//Atualiza o genero ou mantém o atual
				System.out.printf("\nGênero atual: %d%nDigite o tipo do Gênero (1 - POP | 2 - GOSPEL | 3 - FOLK POP | 4 - INDIE FOLK\"\r\n"
						+ "| 5 - K-POP | 6 - COUNTRY | 7 - INFANTIL | 8 - NACIONAL)", genero);
				entrada = leia.nextLine();
				
				genero = entrada.isEmpty() ? genero : Integer.parseInt(entrada);
				System.out.printf("Gênero atual: %d%n", genero);
				
				//Atualiza o estado ou mantém o atual
				System.out.printf("\nEstado atual: %d%nDigite o tipo do Estado (1 - NOVO | 2 - SEMINOVO | 3 - USADO)", estado);
				entrada = leia.nextLine();
				
				estado = entrada.isEmpty() ? estado : Integer.parseInt(entrada);
				System.out.printf("Estado atual: %d%n", estado);
				
				produtoController.atualizarProduto(new CD(id, artista, album, genero, estado));
				
			} else {
				System.out.printf("\nO CD de ID (%d) não foi encontrado!", id);
			}
			
		}
		

		public static void buscarPorGenero() {
			
			System.out.printf("\nGêneros: 1 - POP | 2 - GOSPEL | 3 - FOLK POP | 4 - INDIE FOLK\"\r\n"
					                 + "| 5 - K-POP | 6 - COUNTRY | 7 - INFANTIL | 8 - NACIONAL)");
			System.out.print("Digite o tipo do gênero que deseja buscar: ");
			int genero = leia.nextInt();
			leia.nextLine();
			
			produtoController.listarPorGenero(genero);
		}
		

		public static void buscarPorEstado() {
			
			System.out.printf("\nEstados: 1 - NOVO | 2 - SEMINOVO | 3 - USADO)");
			System.out.print("Digite o tipo do produto: ");
			int estado = leia.nextInt();
			leia.nextLine();
			
			produtoController.listarPorEstado(estado);
		}
		

	}
