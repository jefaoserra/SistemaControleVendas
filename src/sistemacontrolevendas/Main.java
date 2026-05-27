//package sistemacontrolevendas;

//public class Main {

   // public static void main(String[] args) {
     //   TelaLogin tela = new TelaLogin();
       // tela.setVisible(true);
   // }
//}

package sistemacontrolevendas;

public class Main {

    public static void main(String[] args) {
        ConexaoDAO conexao = new ConexaoDAO();
        conexao.conectar();

        TelaLogin tela = new TelaLogin();
        tela.setVisible(true);
    }
}