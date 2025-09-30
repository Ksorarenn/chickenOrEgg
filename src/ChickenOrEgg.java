public class ChickenOrEgg {
    private static String lastWord = "";
    private static final Object lock = new Object();

    public static void main(String[] args) {
        Thread chicken = new Thread(new ChickenTask(), "Курица");
        Thread egg = new Thread(new EggTask(), "Яйцо");

        chicken.start();
        egg.start();

        try {
            chicken.join();
            egg.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        printFinalResult();
    }

    public static void setLastWord(String word) {
        synchronized(lock) {
            lastWord = word;
            System.out.println(Thread.currentThread().getName() +
                    " сказал: \"" + word + "\"");
        }
    }

    public static void printFinalResult() {
        synchronized(lock) {
            System.out.println("\nОкончательный результат");
            System.out.println("Последнее слово: " + lastWord);
            if ("Курица".equals(lastWord)) {
                System.out.println("победа курочки!");
            } else {
                System.out.println("победа яичка!");
            }
        }
    }
}

class ChickenTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            ChickenOrEgg.setLastWord("Курица");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class EggTask implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            ChickenOrEgg.setLastWord("Яйцо");
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}