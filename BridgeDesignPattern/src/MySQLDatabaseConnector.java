public class MySQLDatabaseConnector implements DatebaseConnector{

    protected DatebasePlatform platform;

    public MySQLDatabaseConnector(DatebasePlatform platform){
        this.platform = platform;
    }

    @Override
    public void connect() {
        System.out.println("MySQL veritabanına bağlantı sağlanılıyor...");
        platform.configureConnection();
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Sorgu çalıştırıldı.... Sonuçlar bekleniyor.." + query);
    }
}
