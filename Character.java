import java.util.*
import java.io.*

public class Character extends CharSheet {
  Dice dice = new Dice();
  int STR, DEX, CON, INT, WIS, CHA;

  public static void main (String[] args){
    Character c = new Character();
    if (c.chooseSheet()){
      c.start();
    }// end if
  }// end main

  public Character(){
    this.charName = "Dovakin";
    this.STR = 8;
    this.DEX = 18;
    this.CON = 14;
    this.INT = 8;
    this.WIS = 16;
    this.CHA = 14;
  }// end Character

  public Character(String charName){
    Scanner sc = new Scanner(System.in);
    this.charName = charName;
    this.STR = this.getStat("STR");
    this.DEX = this.getStat("DEX");
    this.CON = this.getStat("CON");
    this.INT = this.getStat("INT");
    this.WIS = this.getStat("WIS");
    this.CHA = this.getStat("CHA");
  }// end Character alt

  public int getStat(String stat){
    boolean keepGoing = true
    Scanner sc = new Scanner(System.in);
    while (keepGoing){
      System.out.print("Please enter " + stat + " value (MIN 8, MAX 20): ");
      int result = sc.nextInt();
      if (result >= 8){
        if (result <= 20){
          keepGoing = false;
        }// end if
      }// end if
    }// end while
    return result;
  }// end getStat

  public String getCharInfo(){
    String info = "Character: " + this.charName;
    info += "STR: " + this.STR;
    info += "DEX: " + this.DEX;
    info += "CON: " + this.CON;
    info += "INT: " + this.INT;
    info += "WIS: " + this.WIS;
    info += "CHA: " + this.CHA;
    return info;
  }// end getCharInfo

  public void start(){
    boolean keepGoing = true;
    String userChoice;
    Scanner sc = new Scanner(System.in);
    while (keepGoing){
      userChoice = this.menu();
      if (userChoice.equals("0")){
        keepGoing = false;
      } else if (userChoice.equals("1")){
        System.out.println("Please Enter Your Saving Roll: ");
        System.out.println("0) STR save");
        System.out.println("1) DEX save");
        System.out.println("2) CON save");
        System.out.println("3) INT save");
        System.out.println("4) WIS save");
        System.out.println("5) CHA save");
        String result = sc.nextLine();
        System.out.println("Save Roll: ");
        this.saveRoll(result);
      } else if (userChoice.equals("2")){
        System.out.println("Which Ability Check Would You Like to Perform?");
        //str based
        System.out.println("0) Athletics");
        //dex based
        System.out.println("1) Acrobatics");
        System.out.println("2) Sleight of Hand");
        System.out.println("3) Stealth");
        //int based
        System.out.println("4) Arcana");
        System.out.println("5) History");
        System.out.println("6) Investigation");
        System.out.println("7) Nature");
        System.out.println("8) Religion");
        //wis based
        System.out.println("9) Animal Handling");
        System.out.println("10) Insight");
        System.out.println("11) Medicine");
        System.out.println("12) Perception");
        System.out.println("13) Survival");
        //cha based
        System.out.println("14) Deception");
        System.out.println("15) Intimidation");
        System.out.println("16) Performance");
        System.out.println("17) Persuasion");
        String result = sc.nextLine();
        System.out.println("Ability Roll: ");
        this.abilityRoll(result);
      } else if (userChoice.equals("3")){
        System.out.println("Roll Dice: ");
        this.dice.getInfo();
      } else if (userChocie.equals("4")){
        System.out.println("Update Character: ");
        this.updateCharacter();
      } else{
        System.out.println("Error, please enter a valid number.");
    }// end while
  }// end start

}// end Character
