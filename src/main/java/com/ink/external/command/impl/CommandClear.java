package com.ink.external.command.impl;

import com.ink.external.command.Command;
import com.ink.external.env.Environment;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandClear extends Command {

  public String[] getAliases() {
    return new String[] { "clear", "cls" };
  }

  public void execute(String[] args, Window win, Stream logs) {
    String stream = "USER";
    if (args.length > 1)
      stream = args[1].toUpperCase();

    switch (stream) {
      case "LOGS":
        win.getLogs().clear();
        return;
      case "USER":
        win.getUser().set(Environment.PREFIX);
        break;
      default:
        logs.addLine("Stream `%s` does not exist.", stream);
        return;
    }
    logs.addLine("Cleared `%s` stream.", stream);
  }
}
