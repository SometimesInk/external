package com.ink.external.window;

import java.io.IOException;

import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.gui2.BasicWindow;
import com.googlecode.lanterna.gui2.GridLayout;
import com.googlecode.lanterna.gui2.MultiWindowTextGUI;
import com.googlecode.lanterna.gui2.Panel;
import com.googlecode.lanterna.screen.Screen;
import com.ink.external.env.Environment;
import com.ink.external.network.ClientTask;
import com.ink.external.stream.Stream;

public class Window {
  private BasicWindow window;
  private Panel main;
  private MultiWindowTextGUI gui;

  private static final int NUMBER_OF_STREAMS = 2;
  private Stream logs;
  private Stream user;

  private InputManager inputManager;

  // Networking
  private ClientTask client;
  private Thread clientThread;

  public Window(MultiWindowTextGUI gui) {
    this.gui = gui;
    TerminalSize size = gui.getScreen().getTerminalSize();
    window = new BasicWindow(Environment.MAIN_WINDOW_TITLE);
    main = new Panel();
    main.setLayoutManager(new GridLayout(NUMBER_OF_STREAMS));

    logs = new Stream(size, Environment.IN_STREAM_TITLE, Environment.WELCOME_MSG);
    user = new Stream(size, Environment.OUT_STREAM_TITLE, Environment.PREFIX);

    // Add streams
    main.addComponent(logs.getPanel());
    main.addComponent(user.getPanel());

    // Add window
    window.setComponent(main);

    // Construct input manager
    this.inputManager = new InputManager(this);
  }

  public void run(Screen screen) throws Exception {
    while (!Environment.STOP_SIGNAL) {
      // Handle keystroke
      inputManager.input(gui, screen);

      Thread.sleep(Environment.WAIT_MS);
      gui.updateScreen();
    }
  }

  // <editor-fold desc="Accessors">

  public void addToGui() {
    gui.addWindow(window);
  }

  public Stream getLogs() {
    return logs;
  }

  public Stream getUser() {
    return user;
  }

  public void connectClient(int port) {
    client = new ClientTask(port, logs, gui);
    clientThread = new Thread(client);
    clientThread.start();
  }

  public void stopClient() {
    if (client != null) {
      client.stop();
    }
  }
  // </editor-fold>
}
