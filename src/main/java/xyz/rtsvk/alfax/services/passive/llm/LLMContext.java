package xyz.rtsvk.alfax.services.passive.llm;

import com.anthropic.client.AnthropicClient;
import com.anthropic.models.messages.*;
import xyz.rtsvk.alfax.services.passive.llm.message.BotMessage;
import xyz.rtsvk.alfax.services.passive.llm.message.IMessage;
import xyz.rtsvk.alfax.services.passive.llm.message.UserMessage;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

public class LLMContext {

    private final List<IMessage> messages = new LinkedList<>();
    private final AnthropicClient client;
    private final String model;
    private final boolean invertMessageHistory;

    public LLMContext(AnthropicClient client, String model, boolean invertMessageHistory) {
        this.client = client;
        this.model = model;
        this.invertMessageHistory = invertMessageHistory;
    }

    public String resolveContext() {
        List<IMessage> history = new LinkedList<>();
        if (this.invertMessageHistory) {
            history.addAll(this.messages.reversed());
        } else {
            history.addAll(this.messages);
        }

        MessageCreateParams.Builder builder = MessageCreateParams.builder()
                .maxTokens(Long.MAX_VALUE)
                .model(this.model);
        for (IMessage message : history) {
            if (message instanceof UserMessage userMsg) {
                builder.addUserMessage(userMsg.getMessage());
            }
            if (message instanceof BotMessage botMsg) {
                builder.addAssistantMessage(botMsg.getMessage());
            }
        }
        Message message = this.client.messages().create(builder.build());
        return message.content().stream()
                .map(ContentBlock::asText)
                .map(TextBlock::text)
                .collect(Collectors.joining());
    }

    public void addUserMessage(String username, String message) {
        this.messages.add(new UserMessage(username, message));
    }

    public void addBotMessage(String message) {
        this.messages.add(new BotMessage(message));
    }
}
