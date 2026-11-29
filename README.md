# DnDDiceRoller

## UML
```mermaid
classDiagram
    class HasMenu{
        <<interface>>
        + menu() String
        + start() void
    }
    class Dice{
        <<Serializable>>
        - numOfDice: int
        - dice: int
        - modifier: int
        + main() void
        + getInfo() void
        + getInfo(int numOfDice, int dice, int modifier) void
        + roll() int
        + setDiceNum(int numOfDice) void
        + getDiceNum() int
        + setDiceType(int dice) void
        + getDiceType() int
        + setModifier(int modifier) void
        + getModifier() int
    }
    class CharSheet{
        <<abstract>>
        <<Serializable>>
        - charName: String
        + chooseSheet() void
        + chooseSheet(charName) void
        + setCharName(charName) void
        + getCharName() String
        + getCharInfo() abstract String
    }
    class Character{
        - dice: Dice
        - int STR, DEX, CON, INT, WIS, CHA, profMod
        + main() void
        + menu() String
        + start() void
        + Character()
        + Character(charName)
        + Character(String charName, int STR, int DEX, int CON, int INT, int WIS, int CHA, int profMod)
        + saveRoll(String save) void
        + abilityRoll(int ability) void
        + updateCharacter() void
        + updateName() void
        + updateStats() void
        + updateSTR() void
        + updateDEX() void
        + updateCON() void
        + updateINT() void
        + updateWIS() void
        + updateCHA() void
        + updateProfMod() void
    }
    class DiceRoller{
        - dice: Dice
        - characters: ArrayList
        + main() void
        + menu() String
        + start() void
        + loadSampleCharacters() void
        + loadCharacters() void
        + saveCharacters() void
        + addCharacter() void
        + deleteCharacter() void
        + listCharacters() void
        + chooseCharacters() void
        + getStat(String stat) int
    }

    HasMenu --> CharSheet: implements
    HasMenu --> DiceRoller: implements
    CharSheet --> Character: extends
    Character --> DiceRoller
    Dice --> DiceRoller
```
## HasMenu
```
interface HasMenu
...................
    String menu()
    void start()
...................
```
## Dice
```
class Dice
....................
int numOfDice, dice, modifier
....................
void main()
void getInfo()
void getInfo(numOfDice, dice, modifier)
int roll()
void setDiceNum(int numOfDice)
int getDiceNum()
void setDiceType(int dice)
int getDiceType()
void setModifier(int modifier)
int getModifier()
```
## CharSheet
```
abstract class CharSheet implements HasMenu, Serializable
....................
String charName
....................
chooseSheet()
chooseSheet(charName)
void setCharName(charName)
String getCharName()
abstract String getCharInfo()
....................
```
## Character
```
....................
Dice dice
int STR, DEX, CON, INT, WIS, CHA, profMod
....................
void main()
Character()
Character(charName)
Character(String charName, int STR, int DEX, int CON, int INT, int WIS, int CHA, int profMod)
String menu()
void start()
void saveRoll(String save)
void abilityRoll(int ability)
void updateCharacter()
void updateName()
void updateStats()
void updateSTR()
void updateDEX()
void updateCON()
void updateINT()
void updateWIS()
void updateCHA()
void updateProfMod()
```
## DiceRoller
```
....................
Dice dice
ArrayList characters
....................
void main()
DiceRoller()
String menu()
void start()
void loadSampleCharacters()
void chooseCharacters()
int getStat(String stat)
void loadCharacters()
void saveCharacters()
void addCharacter()
void deleteCharacter()
void listCharacters()
```
