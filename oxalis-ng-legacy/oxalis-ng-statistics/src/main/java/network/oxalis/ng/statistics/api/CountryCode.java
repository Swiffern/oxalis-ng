package network.oxalis.ng.statistics.api;

import java.io.Serializable;

/**
 * @author Heine Martin Brekken
 */
public class CountryCode implements Serializable {

    String value;

    public CountryCode(String countryCode) {
        if (countryCode == null) {
            value = "";
        } else
            this.value = countryCode;
    }

    public String stringValue() {
        return toString();
    }

    @Override
    public String toString() {
        return value;
    }
}