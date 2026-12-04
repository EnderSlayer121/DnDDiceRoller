import java.util.*;
import java.io.*;

public class Character extends CharSheet {
  Dice dice = new Dice();
  int STR, DEX, CON, INT, WIS, CHA, profMod;

  public static void main (String[] args){
    Character c = new Character();
    c.start();
   /* if (c.chooseSheet()){
      c.start();
    }// end if*/
  }// end main

  public Character(){
    this.charName = "Dovakin";
    this.STR = 8;
    this.DEX = 18;
    this.CON = 14;
    this.INT = 8;
    this.WIS = 16;
    this.CHA = 14;
    this.profMod = 4;
  }// end Character

  public Character(String charName){
    this.charName = charName;
    this.STR = this.dice.getInfo(3, 6, 0);
    this.DEX = this.dice.getInfo(3, 6, 0);
    this.CON = this.dice.getInfo(3, 6, 0);
    this.INT = this.dice.getInfo(3, 6, 0);
    this.WIS = this.dice.getInfo(3, 6, 0);
    this.CHA = this.dice.getInfo(3, 6, 0);
    this.profMod = 2;
  }// end Character alt

  public Character(String charName, int STR, int DEX, int CON, int INT, int WIS, int CHA, int profMod){
    this.charName = charName;
    this.STR = STR;
    this.DEX = DEX;
    this.CON = CON;
    this.INT = INT;
    this.WIS = WIS;
    this.CHA = CHA;
    this.profMod = profMod;
  }// end Character alt 2

  public void getCharInfo(){
    System.out.println("Character: " + this.charName);
    System.out.println("STR: " + this.STR);
    System.out.println("DEX: " + this.DEX);
    System.out.println("CON: " + this.CON);
    System.out.println("INT: " + this.INT);
    System.out.println("WIS: " + this.WIS);
    System.out.println("CHA: " + this.CHA);
    System.out.println("Profiency Mod: " + this.profMod);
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
        boolean keepGoing1 = true;
	while (keepGoing1){
          System.out.println("Please Enter Your Saving Roll: ");
          System.out.println("0) STR save");
          System.out.println("1) DEX save");
          System.out.println("2) CON save");
          System.out.println("3) INT save");
          System.out.println("4) WIS save");
          System.out.println("5) CHA save");
          String result = sc.nextLine();
	        System.out.println();
	        if (result.matches("(?i)0|1|2|3|4|5")){
            System.out.println("Save Roll: ");
            this.saveRoll(result);
	          keepGoing1 = false;
	        } else {
            System.out.println("Error. Invalid Input.");
	        }// end if
	      }// end while
      } else if (userChoice.equals("2")){
	      int result;
	      boolean keepGoing1 = true;
	      while (keepGoing1){
	        try {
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
            result = sc.nextInt();
            if (result >= 0 && result < 18){
	            System.out.println();
              System.out.println("Ability Roll: ");
              this.abilityRoll(result);
              keepGoing1 = false;
            } else {
              System.out.println("Error, Invalid Input.");
            }// end if
	        } catch (Exception e){
	          System.out.println("Error, Invalid Input.");
	          sc.nextLine();
	        }// end try catch
        }// end while
      } else if (userChoice.equals("3")){
	System.out.println("Dice Roll: ");
        this.dice.getInfo();
      } else if (userChoice.equals("4")){
        System.out.println("Update Character: ");
        this.updateCharacter();
      } else if (userChoice.equals("5")){
        System.out.println("Character Info: ");
	this.getCharInfo();
      } else{
        System.out.println("Error, please enter a valid number.");
      }// end if
    }// end while
  }// end start

  public String menu(){
    Scanner sc = new Scanner(System.in);
    System.out.println(this.charName + "'s Menu:");
    System.out.println();
    System.out.println("0) Quit");
    System.out.println("1) Make a Saving Check");
    System.out.println("2) Make an Ability Check");
    System.out.println("3) Make a Roll");
    System.out.println("4) Update Character");
    System.out.println("5) See Character Info");
    System.out.println();
    System.out.print("Actions - 0-5: ");
    String userInput = sc.nextLine();
    return userInput;
  }// end menu

  public void saveRoll(String save){
    int saveRoll;
    int modifier = 0;
    Scanner sc = new Scanner(System.in);
    boolean keepGoing = true;
    while (keepGoing){
      System.out.print("Are you proficient? y/n: ");
      String result = sc.nextLine();
      if (result.equals("y")){
        modifier = this.profMod;
	keepGoing = false;
      } else if (result.equals("n")){
        modifier = 0;
	keepGoing = false;
      } else {
        System.out.println("Error. Invalid Input.");
      }// end if
    }// end while
    if (save.equals("0")){
      saveRoll = this.STR;
    } else if (save.equals("1")){
      saveRoll = this.DEX;
    } else if (save.equals("2")){
      saveRoll = this.CON;
    } else if (save.equals("3")){
      saveRoll = this.INT;
    } else if (save.equals("4")){
      saveRoll = this.WIS;
    } else if (save.equals("5")){
      saveRoll = this.CHA;
    } else {
      saveRoll = 0;
    } // end if
    if (saveRoll == 8 || saveRoll == 9){
      modifier += -1;
    } else if (saveRoll == 10 || saveRoll == 11){
      modifier += 0;
    } else if (saveRoll == 12 || saveRoll == 13){
      modifier += 1;
    } else if (saveRoll == 14 || saveRoll == 15){
      modifier += 2;
    } else if (saveRoll == 16 || saveRoll == 17){
      modifier += 3;
    } else if (saveRoll == 18 || saveRoll == 19){
      modifier += 4;
    } else if (saveRoll == 20){
      modifier += 5;
    } else {
      modifier += 0;
    }// end if
    this.dice.getInfo(1, 20, modifier);
  }// end saveRoll

  public void abilityRoll(int ability){
    int statRoll;
    int modifier = 0;
    Scanner sc = new Scanner(System.in);
    boolean keepGoing = true;
    while (keepGoing){
      System.out.print("Are you proficient? y/n: ");
      String result = sc.nextLine();
      if (result.equals("y")){
        modifier = this.profMod;
	keepGoing = false;
      } else if (result.equals("n")){
        modifier = 0;
	keepGoing = false;
      } else {
        System.out.println("Error. Invalid Input.");
      }// end if
    }// end while
    if (ability == 0){
      statRoll = this.STR;
    } else if (ability >= 1 && ability <= 3){
      statRoll = this.DEX;
    } else if (ability >= 4 && ability <= 8){
      statRoll = this.INT;
    } else if (ability >= 9 && ability <= 13){
      statRoll = this.WIS;
    } else if (ability >= 14 && ability <= 17){
      statRoll = this.CHA;
    } else {
      statRoll = 0;
    }// end if
    if (statRoll == 8 || statRoll == 9){
      modifier += -1;
    } else if (statRoll == 10 || statRoll == 11){
      modifier += 0;
    } else if (statRoll == 12 || statRoll == 13){
      modifier += 1;
    } else if (statRoll == 14 || statRoll == 15){
      modifier += 2;
    } else if (statRoll == 16 || statRoll == 17){
      modifier += 3;
    } else if (statRoll == 18 || statRoll == 19){
      modifier += 4;
    } else if (statRoll == 20){
      modifier += 5;
    } else {
      modifier += 0;
    }// end if
    this.dice.getInfo(1, 20, modifier);
  }// end abilityRoll

  public void updateCharacter(){
    Scanner sc = new Scanner(System.in);
    boolean keepGoing = true;
    String result;
    while (keepGoing){
      System.out.println("What would you like to update?");
      System.out.println();
      System.out.println("0) Exit");
      System.out.println("1) Name");
      System.out.println("2) STR stat");
      System.out.println("3) DEX stat");
      System.out.println("4) CON stat");
      System.out.println("5) INT stat");
      System.out.println("6) WIS stat");
      System.out.println("7) CHA stat");
      System.out.println("8) Proficiency Modifier");
      System.out.print("0-8: ");
      result = sc.nextLine();
      if (result.equals("0")){
        keepGoing = false;
      } else if (result.equals("1")){
        this.updateName();
      } else if (result.matches("(?i)2|3|4|5|6|7|8")){
        this.updateStats(result);
      } else {
        System.out.println("Error, invalid input.");
      }// end if
    }// end while
  }// end updateCharacter

  public void updateName(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current Name: " + this.charName);
    System.out.println();
    System.out.print("Please enter new name: ");
    this.charName = sc.nextLine();
  }// end updateName

  public void updateStats(String index){
    Scanner sc = new Scanner(System.in);
    if (index.equals("2")){
      this.updateSTR();
    } else if (index.equals("3")){
      this.updateDEX();
    } else if (index.equals("4")){
      this.updateCON();
    } else if (index.equals("5")){
      this.updateINT();
    } else if (index.equals("6")){
      this.updateWIS();
    } else if (index.equals("7")){
      this.updateCHA();
    } else if (index.equals("8")){
      this.updateProfMod();
    }// end if
  }// end updateStats
  
  public void updateSTR(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current STR: " + this.STR);
    System.out.println();
    System.out.print("Please enter new STR value: ");
    this.STR = sc.nextInt();
  }// end updateSTR

  public void updateDEX(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current DEX: " + this.DEX);
    System.out.println();
    System.out.print("Please enter new DEX value: ");
    this.DEX = sc.nextInt();
  }// end updateDEX

  public void updateCON(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current CON: " + this.CON);
    System.out.println();
    System.out.print("Please enter new CON value: ");
    this.CON = sc.nextInt();
  }// end updateCON

  public void updateINT(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current INT: " + this.INT);
    System.out.println();
    System.out.print("Please enter new INT value: ");
    this.INT = sc.nextInt();
  }// end updateINT

  public void updateWIS(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current WIS: " + this.WIS);
    System.out.println();
    System.out.print("Please enter new WIS value: ");
    this.WIS = sc.nextInt();
  }// end updateWIS

  public void updateCHA(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current CHA: " + this.CHA);
    System.out.println();
    System.out.print("Please enter new CHA value: ");
    this.CHA = sc.nextInt();
  }// end updateCHA

  public void updateProfMod(){
    Scanner sc = new Scanner(System.in);
    System.out.println("Current Proficiency: " + this.profMod);
    System.out.println();
    System.out.print("Please enter new Proficiency value: ");
    this.profMod = sc.nextInt();
  }// end updateProfMod

}// end Character
