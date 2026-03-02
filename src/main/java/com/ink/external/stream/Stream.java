package com.ink.external.stream;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.Label;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.gui2.TextBox;

public class Stream {
  private final Panel panel;
  private final TextBox box;

  public Stream(TerminalSize size, String name, String def) {
    box = new TextBox(new TerminalSize(40, 20), TextBox.Style.MULTI_LINE);
    box.setReadOnly(true);
    box.setText(def);

    panel = new Panel();
    panel.setPreferredSize(new TerminalSize(size.getColumns() / 2 - 5, size.getRows() - 5));
    panel.addComponent(new Label(name));
    panel.addComponent(box);
  }

  // <editor-fold desc="Accessors">

  public Panel getPanel() {
    return panel;
  }

  public TextBox getBox() {
    return box;
  }

  public void set(String str) {
    box.setText(str);
  }

  public void add(String str) {
    box.setText(box.getText() + str);
  }

  public void remove(int n) {
    box.setText(box.getText().substring(0, box.getText().length() - n));
  }

  public void addLine(String line) {
    box.addLine(line);
  }

  public void addLine(String format, Object... args) {
    box.addLine(String.format(format, args));
  }

  public void clear() {
    box.setText("");
  }

  // </editor-fold>
}
