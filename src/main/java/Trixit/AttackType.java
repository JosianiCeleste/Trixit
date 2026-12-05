package Trixit;

public enum AttackType {
    RETREAT("Recuo", "O adversário recua até duas casas."),
    SKIP("Perder a vez", "O adversário perde o próximo turno."),
    BLOCK("Bloqueio", "Bloqueia uma passagem no próximo turno do adversário."),
    STEAL("Roubo", "O adversário perde 5 pontos.");

    private final String name;
    private final String description;

    AttackType(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }
}