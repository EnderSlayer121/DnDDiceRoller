Dice.class: Dice.java
	javac -g Dice.java
testDice: Dice.class
	java Dice
clean: 
	rm *.class
