package rpg.story;

import java.util.List;

public interface StoryView {
    void show(List<String> lines);
    void gameOver();
}