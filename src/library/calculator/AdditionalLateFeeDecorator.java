package library.calculator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ao938
 */
public class AdditionalLateFeeDecorator extends LateFeeDecorator {

    private double additionalFee;

    public AdditionalLateFeeDecorator(
            LateFeeCalculator calculator,
            double additionalFee) {
        super(calculator);
        this.additionalFee = additionalFee;
    }

    @Override
    public double calculateLateFee(int overdueDays) {
        double fee = super.calculateLateFee(overdueDays);

        if (overdueDays <= 0) {
            return fee;
        }

        return fee + additionalFee;
    }
}
