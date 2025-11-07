public class Main {
    public static void main(String[] args) throws InterruptedException {

/*        Thread cisla = new Thread(()->{
for (int i = 1000; i >=1; i--){
    System.out.println("Číslo:" +i);
}
        });

        Thread pismena = new Thread(()->{
            for (char c = 'A'; c <='Z'; c++){
                System.out.println("Písmena:" +c);
            }
        });

        cisla.start();
        pismena.start();*/

        /*Thread spiciVlakno = new Thread(() -> {
            try {
                System.out.println("Vlákno "+Thread.currentThread().getName());
                Thread.sleep(5000);
                System.out.println(Thread.currentThread().getName()+"Doběhlo");
            } catch (InterruptedException e) {
                System.out.println("Vlákno "+Thread.currentThread().getName()+" bylo přerušeno");
            }
        });
        spiciVlakno.start();
      Thread.sleep(1000);
spiciVlakno.interrupt();*/

        Thread zdravitko= new Thread(()->{
            String pozdrav = "Ahoj lidi";
            for (int i = 2; i >=1; i--){
                System.out.println(pozdrav);
            }
        });

        Thread stopka= new Thread(()->{
            String veta = "Tak to by stačilo";
            System.out.println(veta);
        });
        zdravitko.start();
        stopka.start();
        zdravitko.interrupt();
    }
}