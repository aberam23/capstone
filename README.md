THE ELECTRON DOUBLE-SLIT EXPERIMENT By Mandy Abercrombie

The electron double-slit experiment was fundamental for the foundation of Quantum Mechanics. In the experiment, electrons are sent through two small slits, then land on a screen to observe the pattern. Surprisingly, the two separate slits caused the electrons to create a diffraction pattern on the screen, proving that particles can dually act as waves. This project is a computational and numerical replication of the results of the experiment.

When Main is run, user is asked to choose either one or two slits, and how many electrons in the experiment. Then, sanity check is run to verify electrons are connected properly in linked list, and a .png of screen is saved to the project directory.

(New) Technologies Used:

- Java.awt, Java.io, Java.imageio (creating, coloring and saving screen .png)
- Each electron and their coordinates are stored as nodes in a singly linked list.

AI Usage:

- Claude generated the initial code for the classes involving the physics models: applying the de broglie equation, the single/double-slit intensity formulas, and the CDF-based random sampling.
- From there, I edited the code myself, tested each version, and made sure I understood how every class works.

An Important Challenge: 

- A challenging, but fun, part of the project was figuring out how to apply the necessary quantum physics equations in the project to make the model scientifically accurate.

Something I learned:

- I learned about java libraries that I haven’t used before that were required to create the output .png files.
- I also gained more experience developing a new program involving concepts learned in class: Nodes, linked lists, and classes. 

Below shows example outputs for the one and two-slit experiment, each with 50,000 electrons.

<img width="800" height="400" alt="detector_1s_50000e" src="https://github.com/user-attachments/assets/02fe843f-a163-4710-826f-4766045eb5ce" />

<img width="800" height="400" alt="detector_2s_50000e" src="https://github.com/user-attachments/assets/5540792a-5fa9-4d47-93ef-8585d6096323" />
