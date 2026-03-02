package com.ink.external.env;

import java.lang.reflect.Field;

public class Environment {

  public static boolean STOP_SIGNAL = false;
  public static String PREFIX = "$ ";
  public static String WELCOME_MSG = "Welcome to `external`!";
  public static String MAIN_WINDOW_TITLE = "External Client";
  public static int WAIT_MS = 16;
  public static String IN_STREAM_TITLE = "Logs";
  public static String OUT_STREAM_TITLE = "User";
  public static String RECEIVED = "→ ";

  public static void set(String name, String value) throws IllegalArgumentException {
    try {
      Field field = Environment.class.getDeclaredField(name);
      field.setAccessible(true);

      Class<?> type = field.getType();

      if (type == String.class) {
        field.set(null, value);
      } else if (type == int.class) {
        field.setInt(null, Integer.parseInt(value));
      } else if (type == boolean.class) {
        field.setBoolean(null, Boolean.parseBoolean(value));
      } else {
        throw new IllegalArgumentException("Unsupported type `" + type + "`.");
      }

    } catch (NoSuchFieldException e) {
      throw new IllegalArgumentException("No such field `" + name + "`.", e);
    } catch (IllegalAccessException e) {
      throw new RuntimeException("Cannot access field `" + name + "`.", e);
    }
  }

  public static Object get(String name) {
    try {
      Field field = Environment.class.getDeclaredField(name);
      field.setAccessible(true);
      return field.get(null); // Null because static fields
    } catch (NoSuchFieldException e) {
      throw new IllegalArgumentException("No such field `" + name + "`.", e);
    } catch (IllegalAccessException e) {
      throw new RuntimeException("Cannot access field `" + name + "`.", e);
    }
  }
}
