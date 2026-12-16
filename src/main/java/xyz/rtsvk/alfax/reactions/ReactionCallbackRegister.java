package xyz.rtsvk.alfax.reactions;

import discord4j.core.object.emoji.Emoji;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReactionCallbackRegister {

	private final List<IReactionCallback> callbacks;

	public ReactionCallbackRegister() {
		this.callbacks = new ArrayList<>();
	}

	public void addReactionCallback(IReactionCallback reactionCallback) {
		this.callbacks.add(reactionCallback);
	}

	public Optional<IReactionCallback> getReactionCallback(Emoji emoji) {
		return this.callbacks.stream().filter(e -> e.getEmoji().equals(emoji)).findFirst();
	}
}
