package com.pancakeshop.command;

public interface Command {

    void execute();

    void undo();

    String getDescription();
}
