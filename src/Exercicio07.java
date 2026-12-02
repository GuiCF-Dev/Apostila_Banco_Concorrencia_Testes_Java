import java.util.concurrent.atomic.AtomicInteger;

public class Exercicio07 {
    public static void main(String[] args) throws Exception {
        AtomicInteger total = new AtomicInteger();
        Thread primeira = new Thread(() -> incrementar(total));
        Thread segunda = new Thread(() -> incrementar(total));
        primeira.start();
        segunda.start();
        primeira.join();
        segunda.join();
        System.out.println(total.get());
    }

    static void incrementar(AtomicInteger total) {
        for (int i = 0; i < 50; i++) {
            total.incrementAndGet();
        }
    }
}
