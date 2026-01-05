// ---------------------------------------------------------------------------
// Import Section
// ---------------------------------------------------------------------------

// Import everything we need for building a GUI window, placing components,
// and showing images on the screen.
import javax.swing.*;

// Import Java's built-in audio system, which allows us to load and play sounds.
import javax.sound.sampled.*;

// Import the File class so we can point to files in our project folder.
import java.io.File;
import java.io.IOException;


// ---------------------------------------------------------------------------
// Main Class
// ---------------------------------------------------------------------------

// In Java, every program needs at least one class.
// By convention, class names begin with a capital letter.
public class cafe {

    // The main method is the starting point of every Java program.
    public static void main(String[] args) {

        // ===================================================================
        // ===============  START OF GUI (GRAPHICAL WINDOW) ==================
        // ===================================================================

        // Create a JFrame object.
        // A JFrame is basically a blank application window that we can
        // decorate, resize, and place images or buttons onto.
        JFrame frame = new JFrame("Rainy Day in the Cafe");

        // Set the width and height of the window.
        // Width: 800 pixels, Height: 600 pixels.
        frame.setSize(800, 600);

        // Tell Java what to do when the user clicks the "X" button.
        // EXIT_ON_CLOSE means: shut down the entire program.
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Create a JLabel, which is a GUI component that can hold text or images.
        // In this case, we will use the label to hold our cafe picture.
        JLabel imageLabel = new JLabel();

        // Load an image file from the project folder.
        // The file "caferainwindow.png" must be in the same folder as this .java file
        // OR in the root of your project.
        ImageIcon cafeImage = new ImageIcon("caferainwindow.png");

        // Attach the loaded image to the label we just created.
        imageLabel.setIcon(cafeImage);

        // Add the label (with the image inside it) to the main window.
        // JFrames can only hold one main component by default,
        // so the label fills the window.
        frame.add(imageLabel);

        // Make the window visible.
        // Without this, the window exists in memory but does not appear.
        frame.setVisible(true);

        // ===================================================================
        // ===================== END OF GUI SECTION ==========================
        // ===================================================================



        // ===================================================================
        // ==================== START OF AUDIO SECTION =======================
        // ===================================================================

        try {
            // Create a File object that points to our audio file.
            // The file "rainloop.wav" must be in your project’s folder.
            File audioFile = new File("rainloop.wav");

            // Load the audio file into an AudioInputStream.
            // An AudioInputStream lets Java read audio data like a music player.
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile);

            // Create a Clip object.
            // A Clip is a simple audio player built into Java.
            Clip clip = AudioSystem.getClip();

            // Load the audio data from the stream into the Clip object.
            clip.open(audioStream);

            // Tell the clip to loop forever.
            // LOOP_CONTINUOUSLY means: when the sound reaches the end,
            // start it again automatically.
            clip.loop(Clip.LOOP_CONTINUOUSLY);

            // Start playing the audio.
            clip.start();

        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            // If anything goes wrong (like file missing, unsupported format,
            // or no audio device), this catch block runs instead of crashing.
            System.out.println("Error loading or playing audio: " + e.getMessage());
        }

        // ===================================================================
        // ===================== END OF AUDIO SECTION =========================
        // ===================================================================
    }
}