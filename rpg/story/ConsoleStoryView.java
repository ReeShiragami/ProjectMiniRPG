package rpg.story;

import java.util.List;
import java.util.Scanner;

public class ConsoleStoryView implements StoryView {

    private final Scanner in;
    private final boolean waitForEnter;

    public ConsoleStoryView(Scanner in) { this(in, true); }

    public ConsoleStoryView(Scanner in, boolean waitForEnter) {
        this.in = in;
        this.waitForEnter = waitForEnter;
    }

    @Override
    public void show(List<String> lines) {
        System.out.println();
        for (String line : lines) System.out.println(line);
        if (waitForEnter) {
            System.out.print("   [Enter untuk lanjut]");
            in.nextLine();
        }
    }

    @Override
    public void gameOver() {
        System.out.println();
        System.out.println("=== GAME OVER ===");
    }
}