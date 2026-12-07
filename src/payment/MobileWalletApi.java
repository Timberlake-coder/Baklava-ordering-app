package payment;

public class MobileWalletApi {

    private long balanceInTiyin;

    public MobileWalletApi(long balanceInTiyin) {
        if (balanceInTiyin < 0) {
            this.balanceInTiyin = 0;
        } else {
            this.balanceInTiyin = balanceInTiyin;
        }
    }

    public String sendPayment(String phone, long amountInTiyin) {
        if (phone == null || phone.trim().length() == 0) {
            return "REJECTED";
        }
        if (amountInTiyin <= 0 || amountInTiyin > balanceInTiyin) {
            return "REJECTED";
        }
        balanceInTiyin = balanceInTiyin - amountInTiyin;
        return "SUCCESS";
    }

    public long getBalanceInTiyin() {
        return balanceInTiyin;
    }
}
