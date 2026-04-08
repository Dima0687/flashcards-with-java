package de.eisner;

import java.util.*;

public class FlashcardDeck {
    private final LinkedHashMap<String, String> cards = new LinkedHashMap<>();
    private final LinkedHashMap<String, Integer> mistakes = new LinkedHashMap<>();
    private final Set<String> usedDefinitions = new HashSet<>();

    public boolean containsTerm(String term) {
        return cards.containsKey(term);
    }

    public boolean containsDefinition(String definition) {
        return usedDefinitions.contains(definition);
    }

    public void addCard(String term, String definition, int mistakeCount) {
        cards.put(term, definition);
        mistakes.put(term, mistakeCount);
        usedDefinitions.add(definition);
    }

    public boolean removeCard(String term) {
        if (!cards.containsKey(term)) return false;
        usedDefinitions.remove(cards.get(term));
        cards.remove(term);
        mistakes.remove(term);
        return true;
    }

    public void importCard(String term, String definition, int mistakeCount) {
        if (cards.containsKey(term)) {
            usedDefinitions.remove(cards.get(term));
        }
        cards.put(term, definition);
        mistakes.put(term, mistakeCount);
        usedDefinitions.add(definition);
    }

    public void addMistake(String term) {
        mistakes.put(term, mistakes.getOrDefault(term, 0) + 1);
    }

    public int getMistakes(String term) {
        return mistakes.getOrDefault(term, 0);
    }

    public void resetStats() {
        for (String term : mistakes.keySet()) {
            mistakes.put(term, 0);
        }
    }

    public Map<String, Integer> getMistakesMap() {
        return mistakes;
    }

    public Optional<String> findTermByDefinition(String definition) {
        return cards.entrySet().stream()
                .filter(e -> e.getValue().equals(definition))
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public List<Map.Entry<String, String>> getCards() {
        return new ArrayList<>(cards.entrySet());
    }

    public int size() {
        return cards.size();
    }
}