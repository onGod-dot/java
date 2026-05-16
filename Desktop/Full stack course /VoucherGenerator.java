import java.util.HashSet;
import java.util.Random;

public class VoucherGenerator {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final int CODE_LENGTH = 6; // Length of voucher code
    private static final int NUMBER_OF_CODES = 10; // Number of vouchers to generate

    public static void main(String[] args) {
        HashSet<String> vouchers = generateVouchers(NUMBER_OF_CODES, CODE_LENGTH);
        
        // Display generated vouchers
        System.out.println("Generated Vouchers:");
        for (String code : vouchers) {
            System.out.println(code);
        }
    }

    public static HashSet<String> generateVouchers(int count, int length) {
        HashSet<String> voucherSet = new HashSet<>();
        Random random = new Random();

        while (voucherSet.size() < count) {
            StringBuilder code = new StringBuilder();
            for (int i = 0; i < length; i++) {
                code.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
            }
            voucherSet.add(code.toString()); // Ensure uniqueness
        }

        return voucherSet;
    }
}
