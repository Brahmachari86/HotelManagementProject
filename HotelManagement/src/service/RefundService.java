package service;


import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import model.Booking;
import model.RefundTransaction;

public class RefundService {

    private List<RefundTransaction> refunds = new ArrayList<>();

    private int refundCounter = 7001;

    public void processRefund(Booking booking) {

        BigDecimal refundAmount = booking.getPaidAmount();

        // No refund required if customer has not paid
        if (refundAmount.compareTo(BigDecimal.ZERO) <= 0) {

            System.out.println("No refund required. No payment was made.");
            return;
        }

        // Prevent duplicate refunds
        if (booking.getRefundedAmount().compareTo(BigDecimal.ZERO) > 0) {
            System.out.println("Refund has already been processed.");
            return;
        }

        RefundTransaction refund = new RefundTransaction(
                refundCounter,
                booking.getBookingId(),
                refundAmount,
                "Original Payment Method / Manual Processing"
        );

        refunds.add(refund);

        booking.addRefund(refundAmount);

        System.out.println("\nRefund processed successfully!");
        System.out.println(refund);

        refundCounter++;
    }

    public void viewRefundHistory() {

        if (refunds.isEmpty()) {
            System.out.println("No refund transactions found.");
            return;
        }

        System.out.println("\n===== REFUND HISTORY =====");

        for (RefundTransaction refund : refunds) {
            System.out.println(refund);
            System.out.println("-------------------------");
        }
    }
}