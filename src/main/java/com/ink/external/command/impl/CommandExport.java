package com.ink.external.command.impl;

import java.util.Arrays;

import com.ink.external.command.Command;
import com.ink.external.env.Environment;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class CommandExport extends Command {

  public String[] getAliases() {
    return new String[] { "export", "set" };
  }

  public void execute(String[] args, Window win, Stream logs) {
    if (args.length < 3) {
      logs.addLine("Not enough arguments.");
      return;
    }
    String name = args[1];
    String value = String.join(" ", Arrays.copyOfRange(args, 2, args.length));
    Environment.set(name, value);
  }
}
