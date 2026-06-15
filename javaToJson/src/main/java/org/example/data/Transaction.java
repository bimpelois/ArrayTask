package org.example.data;

public class Transaction {
    private String id;
    private String sender;
    private String recipipient;
    private String amount;
    private String localTime;

    @Override
    public String toString(){
        return "Transaction{"+
                "id='" + id + '\'' +
                ", sender='" + sender + '\'' +
                ", recipient='" + recipipient+'\''+
                ", amount'" + amount+ '\'+
                '}';

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSender() {
        return sender;
    }

    public void setSender(String sender) {
        this.sender = sender;
    }

    public String getRecipipient() {
        return recipipient;
    }

    public void setRecipipient(String recipipient) {
        this.recipipient = recipipient;
    }

    public String getAmount() {
        return amount;
    }

    public void setAmount(String amount) {
        this.amount = amount;
    }

    public String getLocalTime() {
        return localTime;
    }

    public void setLocalTime(String localTime) {
        this.localTime = localTime;
    }
}
