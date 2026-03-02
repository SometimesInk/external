package com.ink.external.command.impl;

import com.ink.external.command.Command;
import com.ink.external.env.Environment;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandEcho extends Command {
  private static final String ENV_VAR_PREFIX = "$";

  public String[] getAliases() {
    return new String[] { "echo", "print" };
  }

  public void execute(String[] args, Window win, Stream logs) {
    String total = "";
    try {
      for (int i = 1; i < args.length; i++) {
        total += addArg(args[i].trim(), logs);
      }
    } catch (Exception e) {
      logs.addLine(e.getMessage());
      return;
    }
    logs.addLine(total);
  }

  private String addArg(String arg, Stream logs) {
    if (arg.startsWith(ENV_VAR_PREFIX)) {
      arg = Environment.get(arg.substring(1)).toString();
    }
    return arg + " ";
  }
}
