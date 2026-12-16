package xyz.rtsvk.alfax.reactions.impl;

import discord4j.common.util.Snowflake;
import discord4j.core.object.emoji.Emoji;
import discord4j.core.object.entity.Message;
import discord4j.core.object.entity.User;
import discord4j.core.object.entity.channel.MessageChannel;
import discord4j.core.object.entity.channel.PrivateChannel;
import discord4j.discordjson.json.MessageReferenceData;
import xyz.rtsvk.alfax.reactions.IReactionCallback;
import xyz.rtsvk.alfax.util.text.MessageManager;
import xyz.rtsvk.alfax.util.text.TextUtils;

public class BookmarkReactionCallback implements IReactionCallback {
	@Override
	public void handle(Message message, User whoClicked, MessageManager lang, long reactionsCount) throws Exception {
		String guildId;
		if (message.getGuildId().isPresent()) {
			guildId = message.getGuildId().get().asString();
		} else {
			guildId = "@me";
		}
		String channelId = message.getChannelId().asString();
		Snowflake messageId = message.getId();
		String messageURL = TextUtils.format(
				"https://discord.com/channels/${0}/${1}/${2}", guildId, channelId, messageId.asString());

		PrivateChannel dm = whoClicked.getPrivateChannel().block();
		if (dm != null) {
			dm.createMessage(lang.getFormattedString("reaction.bookmark.message")
					.addParam("link", messageURL).build()).block();
			return;
		}

		MessageChannel channel = message.getChannel().block();
		if (channel == null) {
			// should never happen, but we need to handle this fuckass state somehow
			throw new IllegalStateException("Channel does not exist apparently");
		}
		MessageReferenceData referenceData = MessageReferenceData.builder()
				.guildId(guildId)
				.channelId(channelId)
				.messageId(messageId.asString())
				.build();
		channel.createMessage(lang.getMessage("general.error.dm-fail"))
				.withMessageReference(referenceData).block();
	}

	@Override
	public Emoji getEmoji() {
		return Emoji.unicode("\uD83D\uDD16");
	}
}
