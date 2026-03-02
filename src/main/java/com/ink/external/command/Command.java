package com.ink.external.command;

import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public abstract class Command {
  public abstract String[] getAliases();

  public abstract void execute(String[] args, Window window, Stream logs);

  public boolean containsAlias(String alias) {
    for (String name : getAliases()) {
      if (name.equals(alias))
        return true;
    }
    return false;
  }
}
