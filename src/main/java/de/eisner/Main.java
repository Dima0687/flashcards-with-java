package de.eisner;

import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final List<String> log = new ArrayList<>();
    private static String exportFileNameOnExit = null; // Speichert den Namen für den automatischen Export

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FlashcardDeck deck = new FlashcardDeck();

        String importFileNameOnStart = null;

        for (int i = 0; i < args.length; i++) {
            if ("-import".equals(args[i]) && i + 1 < args.length) {
                importFileNameOnStart = args[i + 1];
            }
            if ("-export".equals(args[i]) && i + 1 < args.length) {
                exportFileNameOnExit = args[i + 1];
            }
        }

        if (importFileNameOnStart != null) {
            importFromFile(deck, importFileNameOnStart);
        }

        while (true) {
            println("Input the action (add, remove, import, export, ask, exit, log, hardest card, reset stats):");
            String action = read(scanner);

            switch (action) {
                case "add" -> addCard(deck, scanner);
                case "remove" -> removeCard(deck, scanner);
                case "import" -> {
                    println("File name:");
                    importFromFile(deck, read(scanner));
                }
                case "export" -> {
                    println("File name:");
                    exportToFile(deck, read(scanner));
                }
                case "ask" -> askCards(deck, scanner);
                case "log" -> saveLog(scanner);
                case "hardest card" -> hardestCard(deck);
                case "reset stats" -> {
                    deck.resetStats();
                    println("Card statistics have been reset.");
                }
                case "exit" -> {
                    println("Bye bye!");
                    // 4. Automatischer Export beim Beenden
                    if (exportFileNameOnExit != null) {
                        exportToFile(deck, exportFileNameOnExit);
                    }
                    return;
                }
                default -> println("Unknown action!");
            }
            println("");
        }
    }

    private static void importFromFile(FlashcardDeck deck, String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            println("File not found.");
            return;
        }

        int count = 0;
        try (Scanner fileScanner = new Scanner(file)) {
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(":");
                if (parts.length == 3) {
                    deck.importCard(parts[0], parts[1], Integer.parseInt(parts[2]));
                    count++;
                }
            }
            println(count + " cards have been loaded.");
        } catch (IOException | NumberFormatException e) {
            println("Error reading file.");
        }
    }

    private static void exportToFile(FlashcardDeck deck, String fileName) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (Map.Entry<String, String> entry : deck.getCards()) {
                String term = entry.getKey();
                writer.println(term + ":" + entry.getValue() + ":" + deck.getMistakes(term));
            }
            println(deck.size() + " cards have been saved.");
        } catch (IOException e) {
            println("Error writing file.");
        }
    }

    private static void println(String text) {
        System.out.println(text);
        log.add(text);
    }

    private static String read(Scanner scanner) {
        String input = scanner.nextLine();
        log.add(input);
        return input;
    }

    private static void addCard(FlashcardDeck deck, Scanner scanner) {
        println("The card:");
        String term = read(scanner);
        if (deck.containsTerm(term)) {
            println("The card \"" + term + "\" already exists.");
            return;
        }
        println("The definition of the card:");
        String definition = read(scanner);
        if (deck.containsDefinition(definition)) {
            println("The definition \"" + definition + "\" already exists.");
            return;
        }
        deck.addCard(term, definition, 0);
        println("The pair (\"" + term + "\":\"" + definition + "\") has been added.");
    }

    private static void removeCard(FlashcardDeck deck, Scanner scanner) {
        println("Which card?");
        String term = read(scanner);
        if (deck.removeCard(term)) {
            println("The card has been removed.");
        } else {
            println("Can't remove \"" + term + "\": there is no such card.");
        }
    }

    private static void askCards(FlashcardDeck deck, Scanner scanner) {
        if (deck.size() == 0) return;
        println("How many times to ask?");
        String input = read(scanner);
        if (!input.matches("\\d+")) return;
        int times = Integer.parseInt(input);

        List<Map.Entry<String, String>> cards = deck.getCards();
        Random random = new Random();

        for (int i = 0; i < times; i++) {
            Map.Entry<String, String> card = cards.get(random.nextInt(cards.size()));
            println("Print the definition of \"" + card.getKey() + "\":");
            String answer = read(scanner);

            if (answer.equals(card.getValue())) {
                println("Correct!");
            } else {
                deck.addMistake(card.getKey());
                Optional<String> otherTerm = deck.findTermByDefinition(answer);
                String wrongMsg = "Wrong. The right answer is \"" + card.getValue() + "\"";
                if (otherTerm.isPresent()) {
                    wrongMsg += ", but your definition is correct for \"" + otherTerm.get() + "\" card.";
                } else {
                    wrongMsg += ".";
                }
                println(wrongMsg);
            }
        }
    }

    private static void hardestCard(FlashcardDeck deck) {
        Map<String, Integer> mistakes = deck.getMistakesMap();
        int maxErrors = mistakes.values().stream().max(Integer::compare).orElse(0);

        if (maxErrors == 0) {
            println("There are no cards with errors.");
            return;
        }

        List<String> hardestCards = mistakes.entrySet().stream()
                .filter(e -> e.getValue() == maxErrors)
                .map(e -> "\"" + e.getKey() + "\"")
                .collect(Collectors.toList());

        if (hardestCards.size() == 1) {
            println("The hardest card is " + hardestCards.getFirst() + ". You have " + maxErrors + " errors answering it.");
        } else {
            String joined = String.join(", ", hardestCards);
            println("The hardest cards are " + joined + ". You have " + maxErrors + " errors answering them.");
        }
    }

    private static void saveLog(Scanner scanner) {
        println("File name:");
        String fileName = read(scanner);
        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
            for (String line : log) {
                writer.println(line);
            }
            println("The log has been saved.");
        } catch (IOException e) {
            println("Error saving log.");
        }
    }
}