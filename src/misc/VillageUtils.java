package misc;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

import charac.Character;

/**
 * Classe utilitaire générique pour afficher des collections avec itérateur et trier les personnages.
 */
public final class VillageUtils {
    private VillageUtils() {
    }

    /**
     * Affiche tous les éléments d'une collection quelconque à l'aide d'un {@code Iterator}.
     *
     * @param <T> le type des éléments de la collection
     * @param items la collection à afficher
     * @param title le titre affiché avant la liste
     */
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

    /**
     * Retourne une nouvelle liste de personnages triée par magie de Noël décroissante.
     *
     * @param characters la liste de personnages à trier
     * @return la liste triée par magie décroissante
     */
    public static List<Character> sortCharactersByMagicDesc(List<Character> characters) {
        List<Character> sorted = new ArrayList<>(characters);
        sorted.sort(Comparator.comparingInt(Character::getMagic).reversed());
        return sorted;
    }
}
