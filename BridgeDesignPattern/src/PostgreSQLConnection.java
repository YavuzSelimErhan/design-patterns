public class PostgreSQLConnection implements DatebasePlatform{

    @Override
    public void configureConnection() {
        System.out.println("PostgreSQL veritabanı için bağlantı sağlandı...");
    }
}
