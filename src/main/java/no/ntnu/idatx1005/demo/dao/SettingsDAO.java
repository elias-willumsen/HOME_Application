package no.ntnu.idatx1005.demo.dao;

/**
 * Database handling that saves user settings.
 *
 * @author Elias André Willumsen
 * @version v1.0.0
 */

import java.sql.Connection;
import java.sql.SQLException;
import no.ntnu.idatx1005.demo.data.Settings;

public class SettingsDAO {
  private final DBConnectionProvider connectionProvider;

  /**
   * Constructor that establishes the connection provider.
   *
   * @param connectionProvider provides the database connection.
   */
  public SettingsDAO(DBConnectionProvider connectionProvider) {
    this.connectionProvider = connectionProvider;
  }

  /**
   * Saves the provided user settings into the database for a specific user.
   *
   * @param settings Settings object containing a user's preferences to be saved.
   * @param userId ID of the user whose settings are being saved.
   * @return true if settings were successfully saved, false otherwise.
   */
  public boolean saveUserSettings(Settings settings, int userId) {
    try (Connection connection = connectionProvider.getConnection()) {
      // TODO: Opprett / kjør SQL spørring her
      return true;
    } catch (SQLException e) {
      e.printStackTrace(); // Evt. kan vi bruke Logger til fil her?
      return false;
    }
  }

  /**
   * Loads user settings from the database for specified user ID.
   *
   * @param userId ID of the user whose settings are to be loaded.
   * @return Settings object containing loaded user settings, or
   *         default settings if no settings are found or an error occurs.
   */
  public Settings loadUserSettings(int userId) {
    Settings loadedSettings = new Settings();
    try (Connection connection = connectionProvider.getConnection()) {
      // TODO: Opprett / kjør SQL spørring her
    } catch (SQLException e) {
      e.printStackTrace(); // Evt. kan vi bruke Logger til fil her?
    }
    return loadedSettings;
  }
}
