package rpg.story;

import java.util.ArrayList;
import java.util.List;

import rpg.model.Player;

//Adegan penutup
public class EndingScene implements Scene {

    private final List<String> lines;
    private final StoryView view;

    public EndingScene(List<String> lines, StoryView view) {
        this.lines = lines;
        this.view = view;
    }

    @Override
    public Result play(Player player) {
        List<String> shown = new ArrayList<>(lines);
        shown.add("");
        shown.add("===Selesai===");
        view.show(shown);
        return Result.CONTINUE;
    }
}
