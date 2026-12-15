package xyz.rtsvk.alfax.services.passive.llm.message;

public record BotMessage(String message) implements IMessage {
    @Override
    public String getMessage() {
        return this.message;
    }
}
