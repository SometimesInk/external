package com.ink.external.command.impl;

import com.ink.external.command.Command;
import com.ink.external.env.Environment;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandExit extends Command {

  public String[] getAliases() {
    return new String[] { "exit", "quit" };
  }

  public void execute(String[] args, Window win, Stream logs) {
    Environment.STOP_SIGNAL = true;
  }
}
