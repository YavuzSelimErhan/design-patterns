public class MySqlConnection implements DatebasePlatform{


    @Override
    public void configureConnection() {
        System.out.println("MySQL veritabanı için bağlantı sağlandı...");
    }
}
