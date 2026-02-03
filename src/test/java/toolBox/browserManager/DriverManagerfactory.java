package toolBox.browserManager;

public class DriverManagerfactory {

    public static DriverManager getManager(DriverType type) {

       DriverManager driverManager = null;

        switch (type){
            case CHROME:
                driverManager = new ChromeDriverManager();
                break;
//            case FIREFOX:
//                driverManager = new FirefoxDriver();
//                break;
                default:
                    System.out.println("Invalid driver type");
                    break;
        }
        return driverManager;
    }
}
