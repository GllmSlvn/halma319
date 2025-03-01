package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.AbstractModelTest;
import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import java.util.HashSet;
import java.util.Set;
import org.junit.Assert;
import org.junit.Test;

/**
 * This class must be implemented by students.
 */
public class StarModelTest extends AbstractModelTest {
  @Override
  public Model getModel(int baseSize) {
    // TODO: Provide new Model object, using factory (your implementation).
    // Example (your factory /model constructor may be different)
    return new StarModelFactory().createModel(baseSize, new String[] {"Max", "Maram", "Roman"});
  }
}
