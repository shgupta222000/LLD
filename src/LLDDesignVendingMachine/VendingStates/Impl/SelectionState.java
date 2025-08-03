package LLDDesignVendingMachine.VendingStates.Impl;

import LLDDesignVendingMachine.Coin;
import LLDDesignVendingMachine.Item;
import LLDDesignVendingMachine.VendingMachine;
import LLDDesignVendingMachine.VendingStates.State;

import java.util.List;

public class SelectionState implements State {

    public SelectionState()
    {
        System.out.println("Currently Vending Machine is in Selection");
    }
    @Override
    public void clickOnInsertCoinButton(VendingMachine machine) throws Exception {

    }

    @Override
    public void clickOnStartProductSelectionButton(VendingMachine machine) throws Exception {

    }

    @Override
    public void insertCoin(VendingMachine machine, Coin coin) throws Exception {

    }

    @Override
    public void chooseProduct(VendingMachine machine, int codeNumber) throws Exception {

    }

    @Override
    public int getChange(int returnChangeMoney) throws Exception {
        return 0;
    }

    @Override
    public Item dispenseProduct(VendingMachine machine, int codeNumber) throws Exception {
        return null;
    }

    @Override
    public List<Coin> refundFullMoney(VendingMachine machine) throws Exception {
        return List.of();
    }

    @Override
    public void updateInventory(VendingMachine machine, Item item, int codeNumber) throws Exception {

    }
}
