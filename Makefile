SRC_DIR = src
BIN_DIR = bin
SRC_FILES = $(shell find $(SRC_DIR) -type f -name "*.java")
CLASS_FILES = $(SRC_FILES:$(SRC_DIR)/%.java=$(BIN_DIR)/%.class)
JAVAC = javac
JAVA = java
JFLAGS = -g
MAIN_CLASS = com.ft.avaj.Main

all: compile

compile: $(CLASS_FILES)

$(BIN_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(BIN_DIR)/$(dir $@)
	$(JAVAC) $(JFLAGS) -d $(BIN_DIR) $<

run: compile
	$(JAVA) -cp $(BIN_DIR) $(MAIN_CLASS) scenario.txt

clean:
	rm -rf $(BIN_DIR)

.PHONY: all compile run clean
