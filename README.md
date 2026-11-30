#PurdueCSPlanner

[Video Link](https://www.wevideo.com/view/4227844065)

To run the project, type

make run

Then answer the questions in terminal.

Project Goal:

This tool will help incoming and current Purdue students plan their CS degree. The user inputs their starting term and maximum credits per term, and the tool builds a sample roadmap by semester for a Purdue CS degree. It will respect course prerequisites and degree requirements.

MVP scope: The tool will be written in Java and will be limited to terminal output. All course, prerequisite, and requirement data will be entered by hand in .txt files. The User enters their data in terminal to minimize complexity.

Example output for an incoming Fall 2026 CS student with a maximum of 16 credits per term:

Sample Schedule:
Fall 2026 (16 credits):
CS180 | Problem Solving And Object-Oriented Programming | 4 credits
CS193 | Tools | 1 credits
MA161 | Plane Analytic Geometry And Calculus I | 5 credits
\#\#\# | (Written communication Elective) | 3 credits
\#\#\# | (Technical writing and presentation) | 3 credits

Spring 2027 (15 credits):
CS182 | Foundations Of Computer Science | 3 credits
CS240 | Programming in C | 3 credits
MA162 | Plane Analytic Geometry And Calculus II | 5 credits
\#\#\# | (Lab science) | 4 credits

...

Tech stack:
Contains only .java and .txt files, terminal I/O
MVP contains external libraries; the standard library only

Future Plans:
  - Include functionality outside CS degree
  - Add support for AP credits and completed courses (done)
  - Full stack public website
