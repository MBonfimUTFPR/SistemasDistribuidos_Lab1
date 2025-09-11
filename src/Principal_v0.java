/**
 * Sistemas Distribuidos - Laboratorio 1
 * 
 * Leitura de Base de Dados Nao Distribuida
 * 
 * Nome da Equipe: Murilo Garrido Volpato e Matheus Bonfim da Rocha
 */

import java.io.*;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.SecureRandom;
import java.util.*;

public class Principal_v0 {

	public final static Path path = Paths
			.get("src\\fortune-br.txt");
	private int NUM_FORTUNES = 0;

	public class FileReader {

		public int countFortunes() throws FileNotFoundException {

			int lineCount = 0;

			InputStream is = new BufferedInputStream(new FileInputStream(
					path.toString()));
			try (BufferedReader br = new BufferedReader(new InputStreamReader(
					is))) {

				String line = "";
				while (!(line == null)) {

					if (line.equals("%"))
						lineCount++;

					line = br.readLine();

				}// fim while

				System.out.println(lineCount);
			} catch (IOException e) {
				System.out.println("SHOW: Excecao na leitura do arquivo.");
			}
			return lineCount;
		}

		public void parser(HashMap<Integer, String> hm)
				throws FileNotFoundException {

			InputStream is = new BufferedInputStream(new FileInputStream(
					path.toString()));
			try (BufferedReader br = new BufferedReader(new InputStreamReader(
					is))) {

				int lineCount = 0;

				String line = "";
				while (!(line == null)) {

					if (line.equals("%"))
						lineCount++;

					line = br.readLine();
					StringBuffer fortune = new StringBuffer();
					while (!(line == null) && !line.equals("%")) {
						fortune.append(line + "\n");
						line = br.readLine();
						// System.out.print(lineCount + ".");
					}

					hm.put(lineCount, fortune.toString());
					System.out.println(fortune.toString());

					System.out.println(lineCount);
				}// fim while

			} catch (IOException e) {
				System.out.println("SHOW: Excecao na leitura do arquivo.");
			}
		}

		public void read(HashMap<Integer, String> hm){
			Random random = new Random();
			int idxUltimaLinha = Collections.max(hm.keySet());
			int idxLinhaAleatoria =  random.nextInt(idxUltimaLinha) + 1;
			String fortuna = hm.get(idxLinhaAleatoria);
			System.out.println("Fortuna aleatoria lida:" + fortuna);
		}

		public void write(HashMap<Integer, String> hm) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Digite a fortuna:");
			String fortuna = sc.nextLine();

			int idxUltimaLinha = Collections.max(hm.keySet());
			int idxNovaLinha = idxUltimaLinha + 1;

			hm.put(idxNovaLinha, fortuna);
			try (BufferedWriter bw = new BufferedWriter(new FileWriter(path.toString(), true))) {

				bw.write("\n%\n");
				bw.write(fortuna);

			}
			catch (IOException e) {
				System.out.println("Erro: " + e.getMessage());
			}

			System.out.println("Fortuna escrita na posi��o " + idxNovaLinha + ": " + fortuna);
		}


	}

	public void iniciar() {

		FileReader fr = new FileReader();
		try {
			NUM_FORTUNES = fr.countFortunes();
			HashMap hm = new HashMap<Integer, String>();
			fr.parser(hm);
			fr.read(hm);
			fr.write(hm);
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}

	}

	public static void main(String[] args) {
		new Principal_v0().iniciar();
	}

}
