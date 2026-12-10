class ShareMarket {
    private final String companyName;
    private int availableShares;

    ShareMarket(String companyName, int initialShares) {
        this.companyName = companyName;
        this.availableShares = initialShares;
    }

    synchronized void buyShares(String buyerName, int quantity) {
        System.out.println(buyerName + " is attempting to buy " + quantity
                + " shares of " + companyName + ".");

        if (quantity <= 0) {
            System.out.println(buyerName + ": Invalid share quantity.");
            return;
        }

        if (availableShares >= quantity) {
            System.out.println("Processing order for " + buyerName + "...");
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            availableShares -= quantity;
            System.out.println(buyerName + " successfully purchased " + quantity + " shares.");
            System.out.println("Remaining shares of " + companyName + ": " + availableShares);
        } else {
            System.out.println(buyerName + " cannot buy " + quantity
                    + " shares. Insufficient shares! Available: " + availableShares);
        }
    }

    synchronized int getAvailableShares() {
        return availableShares;
    }
}

class Buyer extends Thread {
    private final ShareMarket market;
    private final int quantity;

    Buyer(ShareMarket market, String name, int quantity) {
        super(name);
        this.market = market;
        this.quantity = quantity;
    }

    @Override
    public void run() {
        market.buyShares(getName(), quantity);
    }
}

public class Exp09_ShareMarketApp {
    public static void main(String[] args) {
        ShareMarket market = new ShareMarket("TechCorp", 10);

        Buyer b1 = new Buyer(market, "Buyer-1", 4);
        Buyer b2 = new Buyer(market, "Buyer-2", 5);
        Buyer b3 = new Buyer(market, "Buyer-3", 3);

        b1.start();
        b2.start();
        b3.start();

        try {
            b1.join();
            b2.join();
            b3.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("\nMarket closed. Final remaining shares: "
                + market.getAvailableShares());
    }
}
