package com.ink.external.network;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.net.Socket;

import com.googlecode.lanterna.gui2.MultiWindowTextGUI;
import com.ink.external.env.Environment;
import com.ink.external.stream.Stream;
import com.ink.external.window.Window;

public class ClientTask implements Runnable {

  private final int port;
  private final Stream logs;
  private final MultiWindowTextGUI gui;
  private volatile boolean running = true;

  private Socket socket;
  private BufferedReader reader;
  private BufferedWriter writer;

  public ClientTask(int port, Stream logs, MultiWindowTextGUI gui) {
    this.port = port;
    this.logs = logs;
    this.gui = gui;
  }

  @Override
  public void run() {
    try {
      socket = new Socket("localhost", port);

      reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
      writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

      log("Connected.");

      String msg;
      while (running && (msg = reader.readLine()) != null) {
        log(Environment.RECEIVED + msg);
      }
    } catch (IOException e) {
      log("Connection failure.");
      log(e.getMessage());
    } finally {
      shutdown();
    }
  }

  public void send(String msg) throws IOException {
    writer.write(msg);
    writer.newLine();
    writer.flush();
  }

  public void stop() {
    running = false;
    shutdown();
  }

  private void shutdown() {
    try {
      if (reader != null)
        reader.close();
    } catch (Exception ignored) {
    }
    try {
      if (writer != null)
        writer.close();
    } catch (Exception ignored) {
    }
    try {
      if (socket != null)
        socket.close();
    } catch (Exception ignored) {
    }
  }

  private void log(String msg) {
    gui.getGUIThread().invokeLater(() -> {
      logs.addLine(msg);
    });
  }
}
