package com.ink.external.command;

import java.util.ArrayList;
import java.util.List;

import com.ink.external.command.impl.*;
import com.ink.external.window.Window;

public class CommandRegistry {
  private static final List<Command> REGISTRY = new ArrayList<>();

  static {
    REGISTRY.add(new CommandClear());
    REGISTRY.add(new CommandConnect());
    REGISTRY.add(new CommandDisconnect());
    REGISTRY.add(new CommandExit());
    REGISTRY.add(new CommandExport());
    REGISTRY.add(new CommandEcho());
  }

  public static void parse(Window win, String line) {
    if (line.isEmpty())
      return;

    // Get command and args
    String[] args = line.split(" ");

    if (args.length < 0)
      return;

    String alias = args[0];

    // Find command
    Command cmd = find(alias);
    if (cmd != null) {
      // Execute
      cmd.execute(args, win, win.getLogs());
      return;
    }

    win.getLogs().addLine("Command `%s` not found.", alias);
  }

  private static Command find(String alias) {
    for (Command cmd : REGISTRY) {
      if (cmd.containsAlias(alias))
        return cmd;
    }
    return null;
  }
}
