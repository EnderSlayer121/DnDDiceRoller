import java.util.*;
import java.lang.*;
import java.io.*;

public class Dice implements Serializable{
  int numOfDice, dice, modifier;

  public static void main(String[] args){
    Dice dice = new Dice();
   /* dice.tester();*/
  }// end main

  public void getInfo(){
    Scanner sc = new Scanner(System.in);
    boolean keepGoing = true;
    int result;
    try {
      System.out.print("How Many Dice to Roll: ");
      result = sc.nextInt();
      this.setDiceNum(result);
      System.out.println();
      System.out.println("What type of dice?");
      System.out.println("20) d20");
      System.out.println("12) d12");
      System.out.println("10) d10");
      System.out.println("8) d8");
      System.out.println("4) d4");
      System.out.println("2) d2");
      System.out.print("or type any number for a custom dice roll...");
      result = sc.nextInt();
      this.setDiceType(result);
      System.out.println();
      System.out.print("Please enter modifier (0 for no modifier): ");
      result = sc.nextInt();
      this.setModifier(result);
      System.out.println();
      this.roll();
    } catch (Exception e){
      System.out.println(e.getMessage());
    }// end try catch
  }// end construct
  

  public int getInfo(int numOfDice, int dice, int modifier){
    this.setDiceNum(numOfDice);
    this.setDiceType(dice);
    this.setModifier(modifier);
    int total = this.roll();
    return total;
  }// end alt construct


  public int roll(){
    Random rand = new Random();
    int sum = 0;
    int result;
    for (int i = 1; i <= this.numOfDice; i++){
      result = rand.nextInt((this.dice - 1) + 1) + 1;
      System.out.println("Result " + i + " is " + result);
      sum += result;
    }// end for
    System.out.println(sum + " + " + this.modifier);
    sum += this.modifier;
    System.out.println();
    System.out.println();
    System.out.println("Total: " + sum);
    System.out.println();
    return sum;
  }// end roll

  public void setDiceNum(int numOfDice){
    this.numOfDice = numOfDice;
  }// end setDiceNum

  public int getDiceNum(){
    return this.numOfDice;
  }// end getDiceNum

  public void setDiceType(int dice){
    this.dice = dice;
  }// end setDiceType

  public int getDiceType(){
    return this.dice;
  }// end getDiceType

  public void setModifier(int modifier){
    this.modifier = modifier;
  }// end setModifier

  public int getModifier(){
    return this.modifier;
  }// end getModifier
 
  //TESTING CLASS ONLY
/*  public void tester(){
    this.getInfo();
    this.getInfo(5, 20, 3); 
  }// end tester*/
}// end Dice

