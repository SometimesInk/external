package com.ink.external.command.impl;

import com.ink.external.command.Command;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandDisconnect extends Command {

  public String[] getAliases() {
    return new String[] { "disc", };
  }

  public void execute(String[] args, Window win, Stream logs) {
    win.stopClient();
    logs.addLine("Stopped client.");
  }
}
