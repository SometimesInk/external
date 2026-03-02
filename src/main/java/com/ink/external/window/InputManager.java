package com.ink.external.window;

import java.io.IOException;

import com.googlecode.lanterna.gui2.MultiWindowTextGUI;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.ink.external.command.CommandRegistry;
import com.ink.external.env.Environment;

public class InputManager {
  private final Window parent;
  private StringBuffer buffer = new StringBuffer();

  public InputManager(Window parent) {
    this.parent = parent;
  }

  public void input(MultiWindowTextGUI gui, Screen screen) throws IOException {

    KeyStroke key = screen.pollInput();
    if (key == null)
      return;
    assert key != null;

    // Return if parsed a special key
    if (key.getKeyType() != KeyType.Character) {
      parseSpecialKeys(key);
      return;
    }

    // Add character to buffer and window
    buffer.append(key.getCharacter());
    parent.getUser().add(key.getCharacter().toString());
  }

  private void parseSpecialKeys(KeyStroke key) {
    if (key.getKeyType() == KeyType.Backspace) {
      if (buffer.length() <= 0)
        return;

      // Remove last character
      parent.getUser().remove(1);
      buffer.deleteCharAt(buffer.length() - 1);
      return;
    }

    if (key.getKeyType() == KeyType.Enter) {
      System.out.println("Entered with line: " + buffer.toString().trim());

      // Reset buffer and add new line
      parent.getUser().addLine(Environment.PREFIX);
      CommandRegistry.parse(parent, buffer.toString().trim());
      buffer.setLength(0);
      return;
    }
  }
}
