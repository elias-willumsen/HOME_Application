package no.ntnu.idatx1005.demo.dao;

/**
 * Database handling that saves user settings.
 *
 * @author Elias André Willumsen
 * @version v1.0.0
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import no.ntnu.idatx1005.demo.data.Settings;

public class SettingsDAO {
  private final DBConnectionProvider connectionProvider;

  /**
   * Constructor that establishes the connection provider.
   */
  public SettingsDAO() {
    this.connectionProvider = DBConnectionProvider.instance();
  }

  /**
   * Saves the provided user settings into the database for a specific user.
   *
   * @param settings Settings object containing a user's preferences to be saved.
   * @param userId ID of the user whose settings are being saved.
   * @return true if settings were successfully saved, false otherwise.
   */
  public boolean saveUserSettings(Settings settings, int userId) {
    String sql = """
        INSERT INTO user_settings(user_id, dark_mode, font, font_size, language)
        VALUES (?, ?, ?, ?, ?)
        ON DUPLICATE KEY UPDATE
          dark_mode = VALUES(dark_mode),
          font = VALUES(font),
          font_size = VALUES(font_size),
          language = VALUES(language)
    """;
    try (Connection connection = connectionProvider.getConnection();
         PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setInt(1, userId);
      ps.setBoolean(2, settings.getDarkMode());
      ps.setString(3, settings.getFont());
      ps.setInt(4, settings.getFontSize());
      ps.setString(5, settings.getLanguage());

      int rows = ps.executeUpdate();
      return rows > 0;
    } catch (SQLException e) {
      e.printStackTrace();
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
    String sql = "SELECT dark_mode, font, font_size, language FROM user_settings WHERE user_id = ?";
    Settings loadedSettings = null;
    try (Connection connection = connectionProvider.getConnection();
         PreparedStatement ps = connection.prepareStatement(sql)) {
      ps.setInt(1, userId);
      try (ResultSet rs = ps.executeQuery()) {
        if (rs.next()) {
          loadedSettings = new Settings();
          loadedSettings.setDarkMode(rs.getBoolean("dark_mode"));
          loadedSettings.setFont(rs.getString("font"));
          loadedSettings.setFontSize(rs.getInt("font_size"));
          loadedSettings.setLanguage(rs.getString("language"));
        }
      }
    } catch (SQLException e) {
      e.printStackTrace();
    }
    return loadedSettings;
  }
}
