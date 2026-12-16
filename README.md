# assignment1-petri-lab

#what the project does:
simulation of small microbe colony. Each microbe is unique by name energy and etc. During each simulation tick, living microbes lose energy through metabolism and microbes with enough energy can divide. Petridish stores microbes in a fixed-size array and provides methods to feed the colony, count living microbes and other functions.

#How to run:
right click the Main.java file and press Run Main.java. 
also can run with bash through:
```bash
javac -d out src/*.java
```

Run the simulation:

```bash
java -cp out Main
```

Run the tests:

```bash
java -cp out PetriTests
```
#screenshots are in docs

#the questions:
1. species is final because it shouldnot be changed after being created. energy is changed only through the class's behaviour, so callers cannot assign an invalid energy value directly. generation is controlled by the division because new generation starts only when the microbe divides

2. tick() stores the original count in before so that only the microbes present at the beginning of the tick are processed. daughters are added to the dish, but they do not live or divide until the next tick. this keeps each tick consistent and prevents newly created microbes from acting immediately.

3. i started writing the code of PetriTests in PetriDish and had a new class inside a class which i thought was a new file at first glance. for the next 30 lines i was writing the code without being able to compile it. then i went to petritests after checking other files for info and noticed it was empty but petridish wasnt. another time i created a public Microbe divide{ without () so i could not understand what was wrong with the code. later i just asked the implemented ai to see what was wrong. it helped

#ai usage:
i used chatgpt at the very start because i could not understand how was i supposed to create new project and so on. to start i asked it to create an example of the code in some files. after when i met some errors with code i used the colipot inside of vscode. then i switched to intellij idea and used chatgpt again. for creating repository, structure and the project itself, i used chatgpt again.

#pls 100
