package xyz.rtsvk.alfax.reactions;

import discord4j.core.object.emoji.Emoji;
import discord4j.core.object.entity.Message;
import discord4j.core.object.entity.User;
import xyz.rtsvk.alfax.util.text.MessageManager;

public interface IReactionCallback {
	void handle(Message message, User whoClicked, MessageManager lang, long reactionsCount) throws Exception;
	Emoji getEmoji();
}
