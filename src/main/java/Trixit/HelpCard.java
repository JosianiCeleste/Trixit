package Trixit;

public class HelpCard extends Card{
   private HelpType type;
    public HelpCard(String name, String description, HelpType type) {
        super(name, description);
        this.type=type;
    }

    //region Getters e Setters
    public HelpType getType() {
        return type;
    }

    public void setType(HelpType type) {
        this.type = type;
    }
    //endregion
}
