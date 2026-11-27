package Trixit;

public class AttackCard extends Card {
    private AttackType type;
    public AttackCard(String name, String description, AttackType type) {
        super(name, description);
        this.type=type;

    }

    //region Getters e Setters
    public AttackType getType() {
        return type;
    }

    public void setType(AttackType type) {
        this.type = type;
    }
    //endregion
}
