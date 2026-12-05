package Trixit;

import java.util.Random;

public class AttackCard extends Card {
    private AttackType type;
    public AttackCard(String name, String description, AttackType type) {
        super(name, description);
        this.type=type;
    }

    private static final Random RANDOM = new Random();
    public static AttackCard random() {
        AttackType[] types = AttackType.values();
        AttackType type = types[RANDOM.nextInt(types.length)];
        return new AttackCard(type.getName(), type.getDescription(), type);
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
