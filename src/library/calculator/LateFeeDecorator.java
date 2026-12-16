package library.calculator;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ao938
 */
public abstract class LateFeeDecorator implements LateFeeCalculator{
    protected LateFeeCalculator calculator;

    public LateFeeDecorator(LateFeeCalculator calculator) {
        this.calculator = calculator;
    }

    @Override
    public double calculateLateFee(int overdueDays) {
        return calculator.calculateLateFee(overdueDays);
    }
}
