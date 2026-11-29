Dice.class: Dice.java
	javac -g Dice.java
CharSheet.class: CharSheet.java HasMenu.class
	javac -g CharSheet.java
HasMenu.class: HasMenu.java
	javac -g HasMenu.java
Character.class: Character.java CharSheet.class Dice.class
	javac -g Character.java
DiceRoller.class: DiceRoller.java Character.class Dice.class HasMenu.class
	javac -g DiceRoller.java
testDice: Dice.class
	java Dice
testCharacter: Character.class
	java Character
run: DiceRoller.class
	java DiceRoller
debug: DiceRoller.class
	jdb DiceRoller
clean: 
	rm *.class
