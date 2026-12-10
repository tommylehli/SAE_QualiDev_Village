package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

import charac.Character;
import charac.Elf;
import charac.LivingSnowman;
import charac.Lycanthrope;
import charac.Sex;
import lycanthrope.Colony;
import lycanthrope.Howl;
import lycanthrope.HowlType;
import misc.Santa;
import misc.VillageUtils;

/**
 * Tests unitaires principaux de l'application (Singleton, hurlements, colonie, bonhomme de neige, tri).
 */
public class VillageTests {

    @Test
    void testSantaSingleton() {
        Santa first = Santa.getInstance();
        Santa second = Santa.getInstance();
        assertSame(first, second);
    }

    @Test
    void testHowlCreationAndNullSafety() {
        Lycanthrope wolf = new Lycanthrope("Fenrir", Sex.MALE, 5);
        Howl howl = new Howl(wolf, HowlType.PACK_BELONGING);

        assertEquals(wolf, howl.getEmitter());
        assertEquals(HowlType.PACK_BELONGING, howl.getType());
        assertFalse(howl.isResponse());
        assertEquals("Appartenance à une meute", HowlType.PACK_BELONGING.getLabel());
        assertThrows(IllegalArgumentException.class, () -> new Howl(null, HowlType.DOMINATION));
    }

    @Test
    void testColonyCreatesPackFromSolitaries() {
        Colony colony = new Colony("Colonie Test");
        colony.addSolitary(new Lycanthrope("Tommy", Sex.MALE, 6, Lycanthrope.Category.ADULT, null, 80, 10, null));
        colony.addSolitary(new Lycanthrope("Anna", Sex.FEMALE, 5, Lycanthrope.Category.ADULT, null, 70, 10, null));

        assertTrue(colony.checkAndCreateNewPack());
        assertEquals(1, colony.getPacks().size());
        assertTrue(colony.getSolitaries().isEmpty());
    }

    @Test
    void testLivingSnowmanMeltsInside() {
        LivingSnowman snowman = new LivingSnowman("Risch", Sex.MALE, 2);
        for (int i = 0; i < 6; i++) {
            assertFalse(snowman.isDead());
            snowman.incrementTurnsInside();
        }
        assertTrue(snowman.isDead());

        snowman.resetTurnsInside();
        assertFalse(snowman.isDead());
    }

    @Test
    void testSortCharactersByMagicDesc() {
        Elf low = new Elf("Lutin1", Sex.MALE, 50);
        low.setMagic(15);
        Elf high = new Elf("Lutin2", Sex.FEMALE, 60);
        high.setMagic(85);

        List<Character> sorted = VillageUtils.sortCharactersByMagicDesc(List.of(low, high));
        assertEquals("Lutin2", sorted.get(0).getName());
        assertEquals("Lutin1", sorted.get(1).getName());
    }
}
