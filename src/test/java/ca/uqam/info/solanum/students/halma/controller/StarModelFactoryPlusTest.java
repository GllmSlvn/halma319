package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import org.junit.Test;

public class StarModelFactoryPlusTest {
  @Test(expected = ModelInitializationException.class)
  public void testCreateModelBaseSizeZeroException() {
    String[] players = new String[] {"Marcel", "Lucien", "Viateur"};
    StarModelFactory modelFactory = new StarModelFactory();
    modelFactory.createModel(0, players);
  }

  @Test(expected = ModelInitializationException.class)
  public void testCreateModelInvalidNumPlayerException() {
    String[] players = new String[] {"Lucien", "Viateur"};
    StarModelFactory modelFactory = new StarModelFactory();
    modelFactory.createModel(3, players);
  }
}