package rpg.story;

import rpg.model.Player;

//Satu potongan alur cerita: dialog, pertarungan, hadiah item, atau ending. 
public interface Scene {

    enum Result { CONTINUE, GAME_OVER }

    Result play(Player player);
}
