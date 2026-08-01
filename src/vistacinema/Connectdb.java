package vistacinema;

import com.mysql.cj.jdbc.MysqlDataSource;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Database connection.
 * Settings are read from config/db.properties (see config/db.properties.example).
 * If the file is missing, safe local defaults are used and a warning is printed.
 */
public class Connectdb {

    private static final Logger LOG = Logger.getLogger(Connectdb.class.getName());
    private static final String CONFIG_PATH = "config/db.properties";

    private static final Properties config = loadConfig();

    private static Properties loadConfig() {
        Properties p = new Properties();
        try (InputStream in = new FileInputStream(CONFIG_PATH)) {
            p.load(in);
        } catch (IOException e) {
            LOG.warning("config/db.properties not found — using built-in defaults (localhost:3306). "
                    + "Copy config/db.properties.example to config/db.properties to configure your MySQL.");
        }
        return p;
    }

    private static String cfg(String key, String fallback) {
        return config.getProperty(key, fallback);
    }

    public static Connection getConnection() throws SQLException {
        MysqlDataSource datasource = new MysqlDataSource();
        datasource.setServerName(cfg("db.host", "localhost"));
        datasource.setPortNumber(Integer.parseInt(cfg("db.port", "3306")));
        datasource.setUser(cfg("db.username", "root"));
        datasource.setPassword(cfg("db.password", ""));
        datasource.setDatabaseName(cfg("db.name", "vistacinema"));
        return datasource.getConnection();
    }
}
