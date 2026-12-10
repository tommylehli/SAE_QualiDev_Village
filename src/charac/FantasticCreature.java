package charac;

public sealed interface FantasticCreature
        permits ChristmasFairy, Elf, LivingSnowman, Lycanthrope, NorthSpirit {
    void beFantastic();
}
