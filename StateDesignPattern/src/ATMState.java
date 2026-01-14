public interface ATMState {

    void insertCard();
    void enterPin(int pin);
    void ejectCard();
    void withdrawCash(int amount);
}
