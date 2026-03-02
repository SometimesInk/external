package com.ink.external.command.impl;

import com.ink.external.command.Command;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandConnect extends Command {

  public String[] getAliases() {
    return new String[] { "connect", "conn" };
  }

  public void execute(String[] args, Window win, Stream logs) {
    if (args.length < 2)
      logs.addLine("Not enough args.");
    try {
      int port = Integer.parseInt(args[1]);
      win.connectClient(port);
      logs.addLine("Connecting to port `%d`.", port);
    } catch (Exception e) {
      logs.addLine("Failed to connect.");
      logs.addLine(e.getMessage());
    }
  }
}
