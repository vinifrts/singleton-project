// exemplo teoria:

//public class Main {
//    public static void main(String[] args) {
//
//        Singleton s1 = Singleton.getInstancia();
//        Singleton s2 = Singleton.getInstancia();
//
//        s1.mostrarMensagem();
//        s2.mostrarMensagem();
//
//        // Verificando se são o mesmo objeto
//        if (s1 == s2) {
//            System.out.println("É a mesma instância!");
//        }
//    }
//}

// exemplo Pratica:

public class Main {
    public static void main(String[] args) {

        usuarioService usuarioService1 = new usuarioService();
        usuarioService usuarioService2 = new usuarioService();

        usuarioService1.listarUsuarios();
        usuarioService2.listarUsuarios();
    }
}