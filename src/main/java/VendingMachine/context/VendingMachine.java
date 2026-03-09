package VendingMachine.context;



import VendingMachine.vendingmachinestates.Coin;
import VendingMachine.vendingmachinestates.State;
import VendingMachine.vendingmachinestates.impl.IdleState;

import java.util.ArrayList;
import java.util.List;

    public class VendingMachine {

        private State vendingMachineState;
        private Inventory inventory;
        private List<Coin> coinList;

        public VendingMachine(){
            vendingMachineState = new State();
            inventory = new Inventory(10);
            coinList = new ArrayList<>();
        }

        public State getVendingMachineState() {
            return vendingMachineState;
        }

        public void setVendingMachineState(State vendingMachineState) {
            this.vendingMachineState = vendingMachineState;
        }

        public Inventory getInventory() {
            return inventory;
        }

        public void setInventory(Inventory inventory) {
            this.inventory = inventory;
        }

        public List<Coin> getCoinList() {
            return coinList;
        }

        public void setCoinList(List<Coin> coinList) {
            this.coinList = coinList;
        }
    }


