package xyz.rtsvk.alfax.services.passive.llm.message;

public record UserMessage(String username, String content) implements IMessage {
    @Override
    public String getMessage() {
        return String.format("%s: %s", this.username, this.content);
    }
}
