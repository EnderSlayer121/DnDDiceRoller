Dice.class: Dice.java
	javac -g Dice.java
CharSheet.class: CharSheet.java HasMenu.class
	javac -g CharSheet.java
HasMenu.class: HasMenu.java
	javac -g HasMenu.java
Character.class: Character.java CharSheet.class Dice.class
	javac -g Character.java
testDice: Dice.class
	java Dice
testCharacter: Character.class
	java Character
clean: 
	rm *.class
