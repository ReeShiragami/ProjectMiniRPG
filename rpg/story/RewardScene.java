package rpg.story;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

import rpg.model.Player;

public class RewardScene implements Scene {

    private final String itemName;
    private final Consumer<Player> grant;
    private final List<String> lines;
    private final StoryView view;

    public RewardScene(String itemName, Consumer<Player> grant, List<String> lines, StoryView view) {
        this.itemName = itemName;
        this.grant = grant;
        this.lines = lines;
        this.view = view;
    }

    @Override
    public Result play(Player player) {
        grant.accept(player);
        List<String> shown = new ArrayList<>(lines);
        shown.add(">> Mendapatkan item: " + itemName);
        view.show(shown);
        return Result.CONTINUE;
    }
}