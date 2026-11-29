package thelastalibi;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class Inventory {

    private Set<String> clues;

    public Inventory() {
        clues = new LinkedHashSet<>();
    }

    public void addClue(String clueName) {
        clues.add(clueName);
    }

    public boolean hasClue(String clueName) {
        return clues.contains(clueName);
    }

    public List<String> getInventory() {
        return new ArrayList<>(clues);
    }

    public int getClueCount() {
        return clues.size();
    }

    public void clearInventory() {
        clues.clear();
    }
}
