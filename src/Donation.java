public class Donation {
    private int donationId;
    private int donorId;
    private double amount;
    private String date;
    private String modeOfPayment;

    // Constructors
    public Donation() {}
    public Donation(int donationId, int donorId, double amount, String date, String modeOfPayment) {
        this.donationId = donationId;
        this.donorId = donorId;
        this.amount = amount;
        this.date = date;
        this.modeOfPayment = modeOfPayment;
    }

    // Getters and Setters
    public int getDonationId() { return donationId; }
    public void setDonationId(int donationId) { this.donationId = donationId; }
    public int getDonorId() { return donorId; }
    public void setDonorId(int donorId) { this.donorId = donorId; }
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getModeOfPayment() { return modeOfPayment; }
    public void setModeOfPayment(String modeOfPayment) { this.modeOfPayment = modeOfPayment; }
}