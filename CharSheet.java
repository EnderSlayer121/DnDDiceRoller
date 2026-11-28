import java.util.*;
import java.io.*;

public abstract class CharSheet implements HasMenu, Serializable {
  String charName = "";

  public boolean chooseSheet(){
    Scanner sc = new Scanner(System.in);
    boolean success = false;
    System.out.print("Please enter character name: ");
    String userInput = sc.nextLine();
    if (userInput.equals(this.charName)){
      success = true;
    }// end if
    return success;
  }// end chooseSheet

  public boolean chooseSheet(String charName){
    boolean success = false;
    if (charName.equals(this.charName)){
      success = true;
    }// end if
    return success;
  }// end chooseSheet alt

  public void setCharName(String charName){
    this.charName = charName;
  }//end setCharName

  public String getCharName(){
    return this.charName;
  }// end getCharName

  public abstract void getCharInfo();

}// end CharSheet
