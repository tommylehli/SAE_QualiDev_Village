package misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import charac.Character;

public final class VillageUtils {
    private VillageUtils() {
    }

    public static <T> void displayCollection(Collection<T> items, String title) {
        System.out.println(title);
        if (items == null || items.isEmpty()) {
            System.out.println("  (aucun élément)");
            return;
        }
        Iterator<T> iterator = items.iterator();
        while (iterator.hasNext()) {
            T item = iterator.next();
            System.out.println("  - " + item);
        }
    }

    public static List<Character> sortCharactersByMagicDesc(List<Character> characters) {
        List<Character> sorted = new ArrayList<>(characters);
        sorted.sort(Comparator.comparingInt(Character::getMagic).reversed());
        return sorted;
    }
}
