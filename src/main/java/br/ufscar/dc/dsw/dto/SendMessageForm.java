package br.ufscar.dc.dsw.dto;

import jakarta.validation.constraints.NotBlank;

public class SendMessageForm {

    @NotBlank(message = "{form.from.notBlank}")
    private String from;

    @NotBlank(message = "{form.to.notBlank}")
    private String to;

    @NotBlank(message = "{form.message.notBlank}")
    private String message;

    public String getFrom() {
        return from;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return String.format("SendMessageForm[from='%s', to='%s', message='%s']", from, to, message);
    }
}
