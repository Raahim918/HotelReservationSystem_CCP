public class ReserverPayer {
    private String cardNumber;

    public ReserverPayer(String cardNumber) {
        if (cardNumber == null || cardNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Card number cannot be empty");
        }
        this.cardNumber = cardNumber.trim();
    }

    public String getCardNumber() {
        return cardNumber;
    }

    @Override
    public String toString() {
        return "ReserverPayer{card='" + cardNumber + "'}";
    }
}