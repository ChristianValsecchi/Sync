import java.util.ArrayList;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Bouncer b = new Bouncer();
        ArrayList<Client> clients = new ArrayList<>();

        for (int i = 0; i < 25; i++) {
            Client c = new Client(b, "C-" + i);
            clients.add(c);
        }
        for (Client c : clients) c.start();
        for (Client c : clients) c.join();

        System.out.println("The club has closed, kids 😎");

    }
}
