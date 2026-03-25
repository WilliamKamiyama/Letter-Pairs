
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

import java.io.FileWriter;

void main() throws IOException {
  Map<String, String> lol = loadMap("letterPairs.txt");
  start_Game();
}

void start_Game() throws IOException{
  Map<String, String> lol = loadMap("letterPairs.txt");
  IO.print("What game?\n");
  IO.print("Random, Add: ");
  Scanner game = new Scanner(System.in);
  String answer = game.nextLine();
  String Answer = answer.toUpperCase();
  if (Answer.equals("RANDOM")){
    printRandomPair(lol);
  } else if (Answer.equals("ADD")) {
    add_Letter_Pair();
  }
}

void quit(String word) throws IOException {
  word = word.toUpperCase();
  if (word.equals("QUIT")){
    System.exit(0);
  } else if (word.equals("RESTART")){
      start_Game();
  }
}
void add_Letter_Pair() throws IOException{
  FileWriter writer = new FileWriter("LetterPairs.txt", true);
  System.out.println("(type 'QUIT' to exit)");
  String userInput = "";
  while (!(userInput.equals("QUIT"))) {
    type_Letter_Pair();
  }
  writer.close();
}

void type_Letter_Pair() throws IOException{
  FileWriter writer = new FileWriter("LetterPairs.txt", true);
  Scanner Input = new Scanner(System.in);
  IO.print("What is the letter pair: ");
  String Letter = Input.nextLine();
  String letter = Letter.toUpperCase(Locale.ROOT);
  quit(letter);
  file_Reader(letter);
  IO.print("What is the Word: ");
  String Word = Input.nextLine();
  String word = Word.toUpperCase();
  quit(word);
  writer.write(letter + "\n" + Word + "\n");
  writer.flush();
  loadMap("letterPairs.txt");
}

void file_Reader(String p) throws IOException {
  BufferedReader reader = new BufferedReader(new FileReader("LetterPairs.txt"));
    for (String lines; (lines = reader.readLine()) != null;){
      if (p.equals(lines)){
        IO.print("Pair is already recorded \n");
        start_Game();
      }
    }
}

public static Map<String, String> loadMap(String filename) throws IOException{
  Map<String, String> map = new HashMap<>();
  BufferedReader br = new BufferedReader(new FileReader(filename));

  String key;
  while ((key = br.readLine()) != null) {
    String value = br.readLine(); // next line is the word
    if (value != null) {
      map.put(key, value);
    }
  }

  br.close();
  return map;
}

public static void printRandomPair(Map<String, String> map) throws IOException {
  List<String> keys = new ArrayList<>(map.keySet());
  Scanner fake = new Scanner(System.in);
  while (!(fake.nextLine().equals("QUIT"))) {
    Random rand = new Random();
    String randomKey = keys.get(rand.nextInt(keys.size()));
    System.out.println("Letter pair: " + randomKey);
    IO.print("The word is ... ");
    String lol = fake.nextLine();
    System.out.println("Word: " + map.get(randomKey));
  }
}
