package ma.gestion.gestiondeprojetagile.enums;

public enum Statut {
    TO_DO, IN_PROGRESS, BLOCKED, IN_TEST, TESTED, DONE;

    // Règle métier : transitions autorisées
    public boolean peutPasserA(Statut cible) {
        return switch (this) {
            case TO_DO       -> cible == IN_PROGRESS;
            case IN_PROGRESS -> cible == BLOCKED || cible == IN_TEST || cible == TO_DO;
            case BLOCKED     -> cible == IN_PROGRESS;
            case IN_TEST     -> cible == TESTED || cible == IN_PROGRESS;
            case TESTED      -> cible == DONE || cible == IN_PROGRESS;
            case DONE        -> false;
        };
    }
}