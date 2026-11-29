JFLAGS = -g
JC = javac
JVM = java

SOURCES = $(wildcard *.java)
CLASSES = $(SOURCES:.java=.class)

default: $(CLASSES)

%.class: %.java
	$(JC) $(JFLAGS) $<

run: $(CLASSES)
	$(JVM) Main

clean:
	$(RM) *.class
