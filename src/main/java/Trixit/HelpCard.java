package Trixit;
import java.util.Random;
public class HelpCard extends Card{
   private HelpType type;
    public HelpCard(String name, String description, HelpType type) {
        super(name, description);
        this.type=type;
    }

    private static final Random RANDOM = new Random();
    public static HelpCard random() {
        HelpType[] types = HelpType.values();
        HelpType type = types[RANDOM.nextInt(types.length)];
        return new HelpCard(type.getName(), type.getDescription(), type);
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
