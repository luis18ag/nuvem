import java.util.Scanner;

public class SistemaDeUpload {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o nome do arquivo para upload (ex: relatorio.pdf): ");
        String arquivo = scanner.nextLine();
        System.out.println("Onde você deseja salvar? (1 - Nuvem, 2 - Disco Local)");
        int escolha = scanner.nextInt();
        Armazenavel serviçoDeUpload = null;
        if (escolha == 1) {
            serviçoDeUpload = new UploadNuvem();
        } else if (escolha == 2) {
            serviçoDeUpload = new UploadLocal();
        }
        if (serviçoDeUpload != null) {
            serviçoDeUpload.salvar(arquivo);
        } else {
            System.out.println("Serviço de upload inválido");
        }
        scanner.close();
    }
}