public class Ticket {
    private Screening screening;
    private String seatNumber;
    private boolean isPaid;
    private String customerEmail; // zakup bez konta – identyfikacja po emailu

    public Ticket(Screening screening, String seatNumber, String customerEmail, boolean isPaid) {
        this.screening = screening;
        this.seatNumber = seatNumber;
        this.customerEmail = customerEmail;
        this.isPaid = isPaid;
    }

    public Screening getScreening() {
        return screening;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public boolean isPaid() {
        return isPaid;
    }

    public String getCustomerEmail() {
        return customerEmail;
    }
}