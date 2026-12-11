package by.nikita;

import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class Messages {

    private static final String BUNDLE_NAME = "messages";

    private static Locale currentLocale = Locale.getDefault();

    public static void setCurrentLocale(Locale currentLocale) {
        Messages.currentLocale = currentLocale;
    }

    public static String get(String name) {
        ResourceBundle bundle = ResourceBundle.getBundle(BUNDLE_NAME, currentLocale);
        return bundle.getString(name);
    }

    public static String get(String name, Object... arguments) {
        String messageTemplate = get(name);
        return MessageFormat.format(messageTemplate, arguments);
    }
}
