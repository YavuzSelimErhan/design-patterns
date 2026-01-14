public class Main {
    public static void main(String[] args) {

        ATMMachine atmMachine = new ATMMachine(1650);

        //Kart takmadan para çekme
        //atmMachine.withdrawCash(650);

        //Kartı çıkaralım. Kart takmadığımız için bizi NoCardState durumuna göndermesi gerekiyor...
        //atmMachine.ejectCard();

        //Kartı taktık. NoCardState durumundan HasCardState durumuna göndermesi gerekiyor...
        atmMachine.insertCard();

        //Kart takılı. Şifre yanlış girildi. HasCardState durumu devam ediyor...
        //atmMachine.enterPin(1111);

        //Kart takılı. Şifre doğru girildi. HasCorrectPinState durumuna geçiliyor...
        atmMachine.enterPin(1234);

        //Kart takılı. Şifre doğru girildi. 650 TL çekiliyor...
        atmMachine.withdrawCash(650);

        //Kart takılı. Şifre doğru girildi. 300 TL çekiliyor...
        atmMachine.withdrawCash(300);

        //Kart takılı. Şifre doğru girildi. 650 TL çekiliyor...
        atmMachine.withdrawCash(1000);
    }
}