# PurdueCSPlanner

Project Goal:

This tool will help incoming and current Purdue students plan their CS degree. The user inputs their starting term and maximum credits per term, and the tool builds a sample roadmap by semester for a Purdue CS degree. It will respect course prerequisites and degree requirements.

MVP scope:
The tool will be written in Java and will be limited to terminal output. All course, prerequisite, and requirement data will be entered by hand in .txt files. The User enters their data in terminal to minimize complexity.

Example output for an incoming Fall 2026 CS student with a maximum of 16 credits per term

Fall 2026 (16 credits)
  CS 180  Object Oriented Programming    (4 credits)
  CS 193 Tools                           (1 credits)
  MA 161  Calculus I                     (5 credits)
  (Written communication elective)       (3 credits)
  (Culture elective)                     (3 credits)

Spring 2027 (14 credits)
  CS 182 Foundations of Computer Science (3 credits)
  CS 240 Programming in C                (3 credits)
  MA 162 Calculus II                     (5 credits)
  (Oral communication elective)          (3 credits)

  ...

Tech stack:
Contains only .java and .txt files, terminal I/O
MVP contains external libraries; the standard library only

Future Plans:
  - Include functionality outside CS degree
  - Add support for AP credits and completed courses
  - Full stack public website

