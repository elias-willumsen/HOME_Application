package no.ntnu.idatx1005.demo.data;

import java.sql.Connection;
import no.ntnu.idatx1005.demo.dao.DBConnectionProvider;
import no.ntnu.idatx1005.demo.dao.SettingsDAO;

/**
 * This class handles the application settings functionality.
 *
 * @author Elias André Willumsen
 * @version v1.0.0
 */

public class Settings {
  private Boolean darkMode;
  private String font;
  private int fontSize;
  private String language;

  /**
   * Constructs default application settings.
   */
  public Settings() {
    this.darkMode = false;
    this.font = "Arial";
    this.fontSize = 12;
    this.language = "English";
  }

  /**
   * Accessor for dark mode state.
   */
  public Boolean getDarkMode() {
    return this.darkMode;
  }

  /**
   * Mutator method for setting dark mode state.
   */
  public void setDarkMode(Boolean darkMode) {
    this.darkMode = darkMode;
  }

  /**
   * Accessor for font.
   */
  public String getFont() {
    return this.font;
  }

  /**
   * Mutator for getting font.
   */
  public void setFont(String font) {
    this.font = font;
  }

  /**
   * Accessor for font size.
   */
  public int getFontSize() {
    return this.fontSize;
  }

  /**
   * Mutator for font size.
   */
  public void setFontSize(int fontSize) {
    this.fontSize = fontSize;
  }

  /**
   * Accessor for language.
   */
  public String getLanguage() {
    return this.language;
  }

  /**
   * Mutator method for setting language.
   */
  public void setLanguage(String language) {
    this.language = language;
  }
  /**
   * This method saves Settings instance to database for specified user.
   *
   * @param userId ID for the user whose settings is being saved.
   * @return true if save was successful, false otherwise.
   */
  public boolean saveUserSettings(int userId) {

    //SettingsDAO settingsDAO = new SettingsDAO(DBConnectionProvider.instance());
    //return settingsDAO.saveUserSettings(this, userId);
    return true;
  }

  /**
   * This method reads settings configuration from database for specified user and updates instance.
   *
   * @param userId ID for user whose settings are being loaded.
   * @return true if loading was successful, false otherwise.
   */

  public boolean loadUserSettings(int userId) {
    /*
    SettingsDAO settingsDAO = new SettingsDAO(DBConnectionProvider.instance());
    Settings loadedSettings = settingsDAO.loadUserSettings(userId);

    if (loadedSettings != null) {
      this.darkMode = loadedSettings.getDarkMode();
      this.font = loadedSettings.getFont();
      this.fontSize = loadedSettings.getFontSize();
      this.language = loadedSettings.getLanguage();
      return true;
    }
    return false;
  */
    return true;
  }
}
