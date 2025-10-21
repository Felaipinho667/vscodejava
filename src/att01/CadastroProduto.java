package src.att01;
public class CadastroProduto {
    
    public static void main(String[] args) {
        
        
        Produto p1 = new Produto();
         p1.id = 10;
         p1.nome = "Monitor";
         p1.descriçao = "Monitor AOC de 24 polegadas e 165hz";
         p1.CodBarras = "122235";   
         p1.valor = 779.99; 
         
         Produto p2 = new Produto();
         p2.id = 14;
         p2.nome = "Mouse";
         p2.descriçao = "Mouse Attack Shark x5 preto com rgb";
         p2.CodBarras = "195756";
         p2.valor = 55.99;

         Produto p3 = new Produto();
         p3.id = 16;
         p3.nome = "Teclado";
         p3.descriçao = "Teclado Redragon APS, mecanico e com rgb ";
         p3.CodBarras = "98585675";
         p3.valor = 199.99;

         System.out.println("\nProduto 1:" );
         System.out.println("ID: " +p1.id);
         System.out.println("Nome: " +p1.nome);
         System.out.println("Descrição: " +p1.descriçao);
         System.out.println("Código de Barras: " +p1.CodBarras);
         System.out.println("Valor: " +p1.valor);

         

         System.out.println("\n\nProduto 2:" );
         System.out.println("ID: " +p2.id);
         System.out.println("Nome: " +p2.nome);
         System.out.println("Descrição: " +p2.descriçao);
         System.out.println("Código de Barras: " +p2.CodBarras);
         System.out.println("Valor: " +p2.valor);

         

         System.out.println("\n\nProduto 3:" );
         System.out.println("ID: " +p3.id);
         System.out.println("Nome: " +p3.nome);
         System.out.println("Descrição: " +p3.descriçao);
         System.out.println("Código de Barras: " +p3.CodBarras);
         System.out.println("Valor: " +p3.valor);
         System.out.print("\n");
        }
}