package rs.ac.uns.ftn.db.jdbc.marketing.connection;

public class ConnectionParams {
    public static final String DRIVER =
            "oracle.jdbc.driver.OracleDriver";

    public static final String LOCAL_CONNECTION_STRING =
            "jdbc:oracle:thin:@//localhost:1522/FREEPDB1";

    public static final String CLASSROOM_CONNECTION_STRING =
            "jdbc:oracle:thin:@192.168.0.102:1522:db2016";

    public static final String USERNAME = "bp2_e";

    public static final String PASSWORD =
            System.getenv().getOrDefault(
                    "BP2_DB_PASSWORD", "Bp2Project2026"
            );
}