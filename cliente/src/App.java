public class App {

    public static void main(String[] args) throws Exception {

        ServidorHTTP.iniciarServidor();

        ThreadTemperatura tTemp =
                new ThreadTemperatura("http://temp:8080/");

        ThreadUmidade tUmid =
                new ThreadUmidade("http://umidade:8080/");

        tTemp.start();
        tUmid.start();

        System.out.println("Threads iniciadas");

        while (true) {
            System.out.println("Cliente rodando outras tarefas enquanto espera as threads");
            Thread.sleep(1500);
        }
    }
}
