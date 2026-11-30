package rpg.story;

import java.util.List;

import rpg.model.Player;

/** Adegan tanpa pertarungan: narasi dan percakapan. */
public class DialogueScene implements Scene {

    private final List<String> lines;
    private final StoryView view;

    public DialogueScene(List<String> lines, StoryView view) {
        this.lines = lines;
        this.view = view;
    }

    @Override
    public Result play(Player player) {
        view.show(lines);
        return Result.CONTINUE;
    }
}