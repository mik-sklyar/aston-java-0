package module3;

import static java.lang.System.out;

// PaymentHandler.java
abstract class PaymentHandler {
    protected PaymentHandler next;

    public void setNext(PaymentHandler next) {
        this.next = next;
    }

    public final void pay(double amount) {
        out.println("Пытаемся оплатить через " + getName());

        if (canPay(amount)) {
            out.printf("Оплачено %.2f через %s%n", amount, getName());
        } else if (next != null) {
            out.println("Недостаточно средств. Передаём дальше.");
            next.pay(amount);
        } else {
            out.println("Все способы оплаты исчерпаны. Это фиаско, братан!");
        }
    }

    protected abstract boolean canPay(double amount);

    protected abstract String getName();
}

// WalletHandler.java
class WalletHandler extends PaymentHandler {
    private final double balance;

    public WalletHandler(double balance) {
        this.balance = balance;
    }

    @Override
    protected boolean canPay(double amount) {
        return balance >= amount;
    }

    @Override
    protected String getName() {
        return "Кошелёк";
    }
}

// CardHandler.java
class CardHandler extends PaymentHandler {
    private final double limit;
    private final String cardNumber;

    public CardHandler(String cardNumber, double limit) {
        this.cardNumber = cardNumber;
        this.limit = limit;
    }

    @Override
    protected boolean canPay(double amount) {
        // какие-нибудь доп проверки банка
        return limit >= amount;
    }

    @Override
    protected String getName() {
        return "карта " + cardNumber;
    }
}


class _AppResponderChain {
    public static void main(String[] args) {
        PaymentHandler wallet = new WalletHandler(50.0);
        PaymentHandler card = new CardHandler("****-1234", 100.0);

        wallet.setNext(card);
        wallet.pay(70.0);
    }
}