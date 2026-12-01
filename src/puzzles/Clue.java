
package puzzles;

public class Clue
{
    private String clueId;
    private String name;
    private String description;
    private String location;

    // Constructor
    public Clue(String clueId, String name,
                String description, String location)
    {
        this.clueId = clueId;
        this.name = name;
        this.description = description;
        this.location = location;
    }

    // Getters
    public String getClueId()
    {
        return clueId;
    }

    public String getName()
    {
        return name;
    }

    public String getDescription()
    {
        return description;
    }

    public String getLocation()
    {
        return location;
    }

    // Display clue information
    public void displayClue()
    {
        System.out.println("Clue: " + name);
        System.out.println("Description: " + description);
        System.out.println("Location: " + location);
    }
}
