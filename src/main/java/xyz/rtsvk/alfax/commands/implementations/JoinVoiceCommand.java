package xyz.rtsvk.alfax.commands.implementations;

import discord4j.core.GatewayDiscordClient;
import discord4j.core.object.VoiceState;
import discord4j.core.object.entity.User;
import reactor.core.publisher.Mono;
import xyz.rtsvk.alfax.guildstate.GuildState;
import xyz.rtsvk.alfax.commands.ICommand;
import xyz.rtsvk.alfax.chatcontext.IChatContext;
import xyz.rtsvk.alfax.util.text.MessageManager;

import java.util.List;

public class JoinVoiceCommand implements ICommand {
	@Override
	public void handle(User user, IChatContext chat, List<String> args, GuildState guildState, GatewayDiscordClient bot, MessageManager language) throws Exception {
		if (chat.isPrivate()) {
			chat.sendMessage(language.getMessage("general.command.dm-not-supported"));
			return;
		}

		user.asMember(guildState.getGuildId())
				.switchIfEmpty(Mono.fromRunnable(() ->
						chat.sendMessage(language.getMessage("command.join-voice.user-not-found"))))
				.flatMap(member -> member.getVoiceState()
						.flatMap(VoiceState::getChannel)
						.switchIfEmpty(Mono.fromRunnable(() ->
								chat.sendMessage(language.getMessage("command.join-voice.not-in-voice")))))
				.doOnNext(guildState::joinVoiceChannel)
				.block();
	}

	@Override
	public String getName() {
		return "join";
	}

	@Override
	public String getDescription() {
		return "command.join-voice.description";
	}

	@Override
	public String getUsage() {
		return "join";
	}

	@Override
	public List<String> getAliases() {
		return List.of();
	}

	@Override
	public int getCooldown() {
		return 0;
	}
}
