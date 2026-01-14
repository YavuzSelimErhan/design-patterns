public class PostgreSQLDatabaseConnector implements DatebaseConnector{

    protected DatebasePlatform platform;

    public PostgreSQLDatabaseConnector(DatebasePlatform platform){
        this.platform = platform;
    }

    @Override
    public void connect() {
        System.out.println("PostgreSQL veritabanına bağlantı sağlanılıyor...");
        platform.configureConnection();
    }

    @Override
    public void executeQuery(String query) {
        System.out.println("Sorgu çalıştırıldı.... Sonuçlar bekleniyor.." + query);
    }
}
