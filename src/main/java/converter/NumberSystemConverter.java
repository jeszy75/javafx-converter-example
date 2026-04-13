package converter;

import javafx.util.StringConverter;

public class NumberSystemConverter extends StringConverter<String> {

    private final int fromRadix;
    private final int toRadix;

    public NumberSystemConverter(int fromRadix, int toRadix) {
        this.fromRadix = fromRadix;
        this.toRadix = toRadix;
    }

    @Override
    public String toString(String s) {
        if (s == null || s.isBlank()) {
            return "";
        }
        final int value = Integer.parseInt(s, toRadix);
        return Integer.toString(value, fromRadix).toUpperCase();
    }

    @Override
    public String fromString(String s) {
        if (s == null || s.isBlank()) {
            return "";
        }
        final int value = Integer.parseInt(s, fromRadix);
        return Integer.toString(value, toRadix).toUpperCase();
    }

}
