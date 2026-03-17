package com.scaler.VendingMachine.services.vendingMachineState;

import com.example.VendingMachine.models.ProductInventory;

public class VendingMachine {
    private static final VendingMachine vendingMachine = new VendingMachine();
    public static VendingMachine getInstance(){
        return vendingMachine;
    }

    private VendingMachineState vendingMachineState;
    private ProductInventory productInventory;


    
}
