package charac;

public enum DominationRank {
    ALPHA('Α', 'α', 24),
    BETA('Β', 'β', 23),
    GAMMA('Γ', 'γ', 22),
    DELTA('Δ', 'δ', 21),
    EPSILON('Ε', 'ε', 20),
    ZETA('Ζ', 'ζ', 19),
    ETA('Η', 'η', 18),
    THETA('Θ', 'θ', 17),
    IOTA('Ι', 'ι', 16),
    KAPPA('Κ', 'κ', 15),
    LAMBDA('Λ', 'λ', 14),
    MU('Μ', 'μ', 13),
    NU('Ν', 'ν', 12),
    XI('Ξ', 'ξ', 11),
    OMICRON('Ο', 'ο', 10),
    PI('Π', 'π', 9),
    RHO('Ρ', 'ρ', 8),
    SIGMA('Σ', 'σ', 7),
    TAU('Τ', 'τ', 6),
    UPSILON('Υ', 'υ', 5),
    PHI('Φ', 'φ', 4),
    CHI('Χ', 'χ', 3),
    PSI('Ψ', 'ψ', 2),
    OMEGA('Ω', 'ω', 1);

    private final char upper;
    private final char lower;
    private final int value;

    DominationRank(char upper, char lower, int value) {
        this.upper = upper;
        this.lower = lower;
        this.value = value;
    }

    public char getUpper() {
        return upper;
    }

    public char getLower() {
        return lower;
    }

    public int getValue() {
        return value;
    }

    public DominationRank higherRank() {
        if (this == ALPHA) return this;              // already the top
        return values()[ordinal() - 1];
    }

    public DominationRank lowerRank() {
        DominationRank[] ranks = values();
        if (ordinal() == ranks.length - 1) return this;  // already OMEGA
        return ranks[ordinal() + 1];
    }

    public boolean isTop() {
        return this == ALPHA;
    }

    public boolean isBottom() {
        return this == OMEGA;
    }
}