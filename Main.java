public class Main {

    // ====== DECORATOR ======

    interface Beverage {
        String getDescription();
        double cost();
    }

    // Базовые напитки
    static class Espresso implements Beverage {
        public String getDescription() { return "Espresso"; }
        public double cost() { return 2.0; }
    }

    static class Tea implements Beverage {
        public String getDescription() { return "Tea"; }
        public double cost() { return 1.5; }
    }

    static class Latte implements Beverage {
        public String getDescription() { return "Latte"; }
        public double cost() { return 2.5; }
    }

    static class Mocha implements Beverage {
        public String getDescription() { return "Mocha"; }
        public double cost() { return 3.0; }
    }

    // Абстрактный декоратор
    static abstract class BeverageDecorator implements Beverage {
        protected Beverage beverage;

        public BeverageDecorator(Beverage beverage) {
            this.beverage = beverage;
        }
    }

    // Добавки
    static class Milk extends BeverageDecorator {
        public Milk(Beverage beverage) { super(beverage); }

        public String getDescription() {
            return beverage.getDescription() + ", Milk";
        }

        public double cost() {
            return beverage.cost() + 0.5;
        }
    }

    static class Sugar extends BeverageDecorator {
        public Sugar(Beverage beverage) { super(beverage); }

        public String getDescription() {
            return beverage.getDescription() + ", Sugar";
        }

        public double cost() {
            return beverage.cost() + 0.2;
        }
    }

    static class WhippedCream extends BeverageDecorator {
        public WhippedCream(Beverage beverage) { super(beverage); }

        public String getDescription() {
            return beverage.getDescription() + ", Whipped Cream";
        }

        public double cost() {
            return beverage.cost() + 0.7;
        }
    }

    // Новые добавки
    static class Caramel extends BeverageDecorator {
        public Caramel(Beverage beverage) { super(beverage); }

        public String getDescription() {
            return beverage.getDescription() + ", Caramel";
        }

        public double cost() {
            return beverage.cost() + 0.6;
        }
    }

    static class Chocolate extends BeverageDecorator {
        public Chocolate(Beverage beverage) { super(beverage); }

        public String getDescription() {
            return beverage.getDescription() + ", Chocolate";
        }

        public double cost() {
            return beverage.cost() + 0.8;
        }
    }

    // ====== ADAPTER ======

    interface IPaymentProcessor {
        void processPayment(double amount);
    }

    // PayPal
    static class PayPalPaymentProcessor implements IPaymentProcessor {
        public void processPayment(double amount) {
            System.out.println("PayPal payment: $" + amount);
        }
    }

    // Stripe (чужой класс)
    static class StripePaymentService {
        public void makeTransaction(double totalAmount) {
            System.out.println("Stripe transaction: $" + totalAmount);
        }
    }

    // Адаптер для Stripe
    static class StripePaymentAdapter implements IPaymentProcessor {
        private StripePaymentService stripe;

        public StripePaymentAdapter(StripePaymentService stripe) {
            this.stripe = stripe;
        }

        public void processPayment(double amount) {
            stripe.makeTransaction(amount);
        }
    }

    // Доп. сервис (Crypto)
    static class CryptoPaymentService {
        public void sendCrypto(double value) {
            System.out.println("Crypto payment: $" + value);
        }
    }

    static class CryptoPaymentAdapter implements IPaymentProcessor {
        private CryptoPaymentService crypto;

        public CryptoPaymentAdapter(CryptoPaymentService crypto) {
            this.crypto = crypto;
        }

        public void processPayment(double amount) {
            crypto.sendCrypto(amount);
        }
    }

    // ====== MAIN (ТЕСТ) ======

    public static void main(String[] args) {

        System.out.println("=== DECORATOR TEST ===");

        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Sugar(drink);
        drink = new WhippedCream(drink);

        System.out.println(drink.getDescription());
        System.out.println("Total cost: $" + drink.cost());

        Beverage drink2 = new Latte();
        drink2 = new Caramel(drink2);
        drink2 = new Chocolate(drink2);

        System.out.println("\n" + drink2.getDescription());
        System.out.println("Total cost: $" + drink2.cost());

        System.out.println("\n=== ADAPTER TEST ===");

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(100);

        IPaymentProcessor stripe =
                new StripePaymentAdapter(new StripePaymentService());
        stripe.processPayment(200);

        IPaymentProcessor crypto =
                new CryptoPaymentAdapter(new CryptoPaymentService());
        crypto.processPayment(300);
    }
}