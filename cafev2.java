// ---------------------------------------------------------------------------
// Import Section
// ---------------------------------------------------------------------------

// Import everything required to build the GUI window, such as JFrame (window),
// JLabel (image holder), JButton (buttons), ImageIcon (images), and JPanel (containers).
import javax.swing.*;

// Import general AWT tools such as layout managers and event handling.
import java.awt.*;        // For layouts like BorderLayout
import java.awt.event.*;  // For listening to button click events

// Import Java's audio system, which allows us to load and play sound files.
import javax.sound.sampled.*;

// Import File class for referencing files inside the computer.
import java.io.File;
import java.io.IOException;


// ---------------------------------------------------------------------------
// Main Class Definition
// ---------------------------------------------------------------------------

// By convention, Java class names should begin with a CAPITAL letter.
// This class is responsible for launching the GUI and controlling audio playback.
public class cafev2 {

    // The main method is the entry point of every Java application.
    public static void main(String[] args) {

        // ===================================================================
        // ===============  START OF GUI (GRAPHICAL WINDOW) ==================
        // ===================================================================

        // Create the main application window (JFrame).
        // Think of a JFrame like a blank canvas that we can place things on.
        JFrame frame = new JFrame("Rainy Day in the Cafe - Version 2.0");

        // Set the dimensions of the window.
        // Width = 800px, Height = 600px.
        frame.setSize(800, 600);

        // Define what happens when the user clicks the window's X button.
        // EXIT_ON_CLOSE = completely shut down the program.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a label that will display our background image.
        JLabel imageLabel = new JLabel();

        // Load the cafe image from your project folder.
        // The file must exist in the same folder as your .java file or in the project root.
        ImageIcon cafeImage = new ImageIcon("caferainwindow.png");

        // Set the image as the icon for the label we created.
        imageLabel.setIcon(cafeImage);

        // Set the layout manager for the frame.
        // BorderLayout allows easy placement of components: TOP, BOTTOM, LEFT, RIGHT, CENTER.
        frame.setLayout(new BorderLayout());


        // ===================================================================
        // ==================== START OF AUDIO + BUTTON SECTION ===============
        // ===================================================================

        try {
            // Create a File object that points to your rain sound WAV file.
            File audioFile = new File("rainloop.wav");

            // Load the audio file into an AudioInputStream.
            // This allows Java to treat the file as an audio source.
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);

            // Create a Clip, which is Java's simple built-in audio player.
            // Marked as final because inner classes (button listeners) will use it.
            final Clip clip = AudioSystem.getClip();

            // Load the audio data into the Clip so it’s ready to play.
            clip.open(audioStream);


            // -------------------------------------------------------------------
            // CREATE BUTTONS
            // -------------------------------------------------------------------

            // Create a button that will start the rain sound.
            JButton startRainButton = new JButton("Play Rain Sound");

            // Add a listener to the button to detect clicks.
            // This is key to event-driven programming: user triggers → code responds.
            startRainButton.addActionListener((ActionEvent e) -> {
                // Tell the audio clip to loop indefinitely.
                clip.loop(Clip.LOOP_CONTINUOUSLY);
                
                // Start the audio. If it's paused/stopped, this resumes it.
                clip.start();
            });

            // Create a second button to stop the sound.
            JButton stopRainButton = new JButton("Stop Rain Sound");

            // Add listener to stop the audio when pressed.
            stopRainButton.addActionListener((ActionEvent e) -> {
                // Immediately stop the audio playback.
                clip.stop();
            });


            // -------------------------------------------------------------------
            // LAYOUT MANAGEMENT FOR BUTTONS
            // -------------------------------------------------------------------

            // Create a panel that will hold the 2 buttons side by side.
            JPanel buttonPanel = new JPanel();

            // Add both buttons to the panel.
            buttonPanel.add(startRainButton);
            buttonPanel.add(stopRainButton);


            // -------------------------------------------------------------------
            // ADD COMPONENTS TO THE MAIN WINDOW
            // -------------------------------------------------------------------

            // Add the cafe image into the center region of the frame.
            frame.add(imageLabel, BorderLayout.CENTER);

            // Add the button panel to the bottom (south) region of the frame.
            frame.add(buttonPanel, BorderLayout.SOUTH);

            // Make the entire window appear on screen.
            frame.setVisible(true);


        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            // If the sound file is missing, damaged, unsupported, or the audio system fails:
            System.out.println("Error loading or playing audio: " + e.getMessage());
        }

        // ===================================================================
        // ===================== END OF AUDIO + BUTTON SECTION ================
        // ===================================================================
    }
}
