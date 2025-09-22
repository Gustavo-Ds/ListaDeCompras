package br.com.listacompras;
import java.util.Scanner;
import java.io.*;
public class ListaDeCompras {
    public static void main(String args[]){
        AdicionarItem();
        ExibirLista();
    }

    public static void AdicionarItem(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite o nome do item que deseja adicionar(Digite 'sair' para terminar de adicionar itens): ");
        String item = sc.nextLine();
        while (!item.equalsIgnoreCase("Sair")){
            try (BufferedWriter bw = new BufferedWriter(new FileWriter("ListaCompras.txt", true))){
                bw.write(item);
                bw.newLine();
            }catch (IOException e){
                System.out.println("Erro ao escrever o arquivo");
                e.printStackTrace();
            }
            System.out.println("Digite outro item(ou digite 'sair'): ");
            item = sc.nextLine();
        }
    }
    public static void ExibirLista(){
        System.out.println("\n Lista de Compras");

        try(BufferedReader br = new BufferedReader(new FileReader("ListaCompras.txt"))) {
            String itemLido;
            while ((itemLido = br.readLine()) !=null){
                System.out.println("- "+itemLido);

            }
        }catch (IOException e){
            System.out.println("Erro ao ler o arquivo");
            e.printStackTrace();
        }

    }
}

