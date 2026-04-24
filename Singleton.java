// EXEMPLO TEORICO SINGLETON

public class Singleton {


    private static Singleton instancia;

    private Singleton() {
        System.out.println("Instância criada!");
    }

    // Método público que retorna a única instância
    public static Singleton getInstancia() {
        if (instancia == null) {
            instancia = new Singleton();
        }
        return instancia;
    }

    public void mostrarMensagem() {
        System.out.println("Usando a mesma instância!");
    }
}