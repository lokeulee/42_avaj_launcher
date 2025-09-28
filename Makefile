SRC = com/ft/avaj

CLASS = out

INPUT_FILE = scenario.txt

MAIN = com/ft/avaj/Main

all: compile run

compile:
	mkdir -p $(CLASS)
	find $(SRC) -name "*.java" > sources.txt
	javac @sources.txt -d $(CLASS)

run:
	java -cp $(CLASS) $(MAIN) $(INPUT_FILE)

clean:
	rm -rf $(CLASS)
	rm simulation.txt
	rm sources.txt

re: clean compile run