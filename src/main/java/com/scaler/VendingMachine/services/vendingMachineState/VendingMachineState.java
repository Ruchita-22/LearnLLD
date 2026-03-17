package com.scaler.VendingMachine.services.vendingMachineState;

public interface VendingMachineState {

    public void clickOnInsertCoinButton(VendingMachine vendingMachine);
    public void insertCoin(VendingMachine vendingMachine);
    public void clickOnProductSelectionButton(VendingMachine vendingMachine);
    public void chooseProduct(VendingMachine vendingMachine);
    public void getChange(VendingMachine vendingMachine);
    public void dispenseProduct(VendingMachine vendingMachine);
    public void refundMoney(VendingMachine vendingMachine);
    public void updateInventory(VendingMachine vendingMachine);

}
