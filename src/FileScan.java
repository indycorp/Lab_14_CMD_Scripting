import javax.swing.JFileChooser;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScan
{
    public static void main(String[] args)
    {
        Path file = null;

        if (args.length > 0)
        {
            // Argument mode: look in the current folder first, then in src
            file = Paths.get(args[0]);
            if (!Files.exists(file))
            {
                file = Paths.get(System.getProperty("user.dir"), "src", args[0]);
            }
            if (!Files.exists(file))
            {
                System.out.println("File not found: " + args[0]);
                return;
            }
        }
        else
        {
            // No argument: let the user pick the file
            JFileChooser chooser = new JFileChooser();

            File srcFolder = new File(System.getProperty("user.dir") + File.separator + "src");
            if (srcFolder.exists())
            {
                chooser.setCurrentDirectory(srcFolder);
            }
            else
            {
                chooser.setCurrentDirectory(new File(System.getProperty("user.dir")));
            }

            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION)
            {
                file = chooser.getSelectedFile().toPath();
            }
            else
            {
                System.out.println("No file was selected. Exiting.");
                return;
            }
        }

        scanFile(file);
    }

    private static void scanFile(Path file)
    {
        int lineCount = 0;
        int wordCount = 0;
        int charCount = 0;

        try (BufferedReader reader = Files.newBufferedReader(file))
        {
            System.out.println("--- Contents of " + file.getFileName() + " ---");
            String line;
            while ((line = reader.readLine()) != null)
            {
                System.out.println(line);

                lineCount++;
                charCount += line.length();

                String trimmed = line.trim();
                if (!trimmed.isEmpty())
                {
                    wordCount += trimmed.split("\\s+").length;
                }
            }

            System.out.println("\n--- Summary Report ---");
            System.out.println("File name: " + file.getFileName());
            System.out.println("Number of lines: " + lineCount);
            System.out.println("Number of words: " + wordCount);
            System.out.println("Number of characters: " + charCount);
        }
        catch (IOException e)
        {
            System.out.println("Error reading the file: " + e.getMessage());
        }
    }
}