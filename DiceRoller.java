import java.util.*;
import java.io.*;

public class DiceRoller implements HasMenu {
  Dice dice = new Dice();
  CharacterList characters = new CharacterList();

  public static void main (String[] args){
    new DiceRoller();
  }// end main

  public DiceRoller(){
    //this.loadSampleCharacters();
    //this.saveCharacters();
    this.loadCharacters();
    this.start();
    this.saveCharacters();
  }// end Constructor

  public String menu(){
    Scanner sc = new Scanner(System.in);
    String userInput;
    System.out.println("DnD Dice Roller: ");
    System.out.println();
    System.out.println("0) Quit");
    System.out.println("1) Roll Dice");
    System.out.println("2) Select Character");
    System.out.println("3) Create Character");
    System.out.println("4) Delete Character");
    System.out.println();
    System.out.println("Actions 0-4: ");
    userInput = sc.nextLine();
    return userInput;
  }// end menu

  public void start(){
    boolean keepGoing = true;
    String userChoice;
    while (keepGoing){
      userChoice = this.menu();
      if (userChoice.equals("0")){
        keepGoing = false;
        System.out.println("Saving Changes...");
      } else if (userChoice.equals("1")){
        System.out.println("Roll Dice: ");
        this.dice.getInfo();
      } else if (userChoice.equals("2")){
        System.out.println("Choose Character: ");
        this.listCharacters();
        this.chooseCharacter();
      } else if (userChoice.equals("3")){
        System.out.println("Create a Character: ");
        this.addCharacter();
      } else if (userChoice.equals("4")){
        System.out.println("Delete a Character:");
        this.deleteCharacter();
      } else {
        System.out.println("Error, invalid input.");
      }// end if
    }// end while
  }// end start

  public void loadSampleCharacters(){
    characters.add(new Character());
    characters.add(new Character("Sera"));
    characters.add(new Character("Vaelkyn"));
  }// end loadSampleCharacters

  public void listCharacters(){
    for (Character character: characters){
      character.getCharInfo();
    }// end for
  }// end listCharacters

  public void chooseCharacter(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Character Name: ");
    String charName = sc.nextLine();
    Character currentCharacter = null;
    Character charFound = null;
    boolean found = false;
    for (Character character: characters){
      currentCharacter = character;
      if (currentCharacter.chooseSheet(charName)){
        found = true;
	charFound = currentCharacter;
      }// end if
    }// end for
    if (!found){
      System.out.println("Character Not Found");
    } else {
      charFound.start();
    }// end if
  }// end chooseCharacter

  public void addCharacter(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Character Name: ");
    String charName = sc.nextLine();
    System.out.println("Proficiency Modifier (number only): ");
    int profMod = sc.nextInt();
    int STR = this.getStat("STR");
    int DEX = this.getStat("DEX");
    int CON = this.getStat("CON");
    int INT = this.getStat("INT");
    int WIS = this.getStat("WIS");
    int CHA = this.getStat("CHA");
    characters.add(new Character(charName, STR, DEX, CON, INT, WIS, CHA, profMod));
  }// end addCharacter

  public int getStat(String stat){
    boolean keepGoing = true;
    Scanner sc = new Scanner(System.in);
    int result = 0;
    while (keepGoing){
      System.out.print("Please enter " + stat + " value (MIN 8, MAX 20): ");
      result = sc.nextInt();
      if (result >= 8){
        if (result <= 20){
          keepGoing = false;
        }// end if
      }// end if
    }// end while
    return result;
  }// end getStat

  public void deleteCharacter(){
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter name of character: ");
    String charName = sc.nextLine();
    Character currentCharacter = null;
    int index = 0;
    for (Character character: characters){
      currentCharacter = character;
      if (!currentCharacter.chooseSheet(charName)){
        index += 1;
        currentCharacter = null;
      }// end if
    }// end for
    if (currentCharacter == null){
      System.out.println("Character Not Found");
    } else {
      currentCharacter = null;
      characters.remove(index);
      this.saveCharacters();
    }// end if
  }// end deleteCharacter

  public void saveCharacters(){
    try {
      FileOutputStream fout = new FileOutputStream("Characters.dat");
      ObjectOutputStream Oout = new ObjectOutputStream(fout);
      Oout.writeObject(characters);
      Oout.close();
      fout.close();
    } catch (Exception e){
      System.out.println(e.getMessage());
    }// end try catch
  }// end saveCharacters

  public void loadCharacters(){
    try {
      FileInputStream fin = new FileInputStream("Characters.dat");
      ObjectInputStream Oin = new ObjectInputStream(fin);
      characters = (CharacterList)Oin.readObject();
      Oin.close();
      fin.close();
    } catch (Exception e){
      System.out.println(e.getMessage());
    }// end try catch
  }// end loadCustomers
}// end DiceRoller

class CharacterList extends ArrayList<Character>{}
