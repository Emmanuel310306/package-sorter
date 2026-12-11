import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Routes parcels into chutes by destination. */
public class Sorter {
    public static final String REJECT = "REJECT";

    private final int capacity;
    private final Map<String, List<Parcel>> chutes = new LinkedHashMap<>();

    public Sorter(int capacity, String... destinations) {
        this.capacity = capacity;
        for (String destination : destinations) {
            chutes.put(destination.toUpperCase(), new ArrayList<>());
        }
        chutes.put(REJECT, new ArrayList<>());
    }

    /** Returns the chute used. Unknown destinations and full chutes go to REJECT. */
    public String sort(Parcel parcel) {
        String key = parcel.destination().trim().toUpperCase();
        List<Parcel> chute = chutes.get(key);
        if (chute == null || key.equals(REJECT) || chute.size() >= capacity) {
            key = REJECT;
        }
        chutes.get(key).add(parcel);
        return key;
    }

    public void printReport() {
        System.out.println("\n--- Chute report ---");
        chutes.forEach((name, parcels) -> {
            String fill = name.equals(REJECT) ? "" : " (" + parcels.size() * 100 / capacity + "% full)";
            System.out.println(name + ": " + parcels.size() + " parcel(s)" + fill);
        });
    }
}
