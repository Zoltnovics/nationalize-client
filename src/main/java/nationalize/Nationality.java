package nationalize;

import com.google.gson.annotations.SerializedName;
import lombok.Data;

import java.util.List;

/**
 * Stores the possible countries of origin for a last name
 *
 * @param count the number of rows examined
 * @param name a lst name for which the possible countries of origin are predicted
 * @param countries a list of the most likely countries
 */

@Data
public class Nationality {

    private long count;
    private String name;

    @SerializedName("country")
    private List<Country> countries;

    @Data
    public static class Country {

        private String countryId;
        private float probability;

    }

}
