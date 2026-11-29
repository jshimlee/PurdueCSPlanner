GS = -g
JC = javac
JVM = java

SRC_DIR = src
OUT_DIR = out

SOURCES = $(wildcard $(SRC_DIR)/*.java)
CLASSES = $(patsubst $(SRC_DIR)/%.java,$(OUT_DIR)/%.class,$(SOURCES))

default: $(CLASSES)

$(OUT_DIR)/%.class: $(SRC_DIR)/%.java
	@mkdir -p $(OUT_DIR)
	$(JC) $(JFLAGS) -d $(OUT_DIR) -cp $(OUT_DIR) -sourcepath $(SRC_DIR) $<

run: $(CLASSES)
	$(JVM) -cp $(OUT_DIR) Main

clean:
	$(RM) -r $(OUT_DIR)

.PHONY: default run clean
