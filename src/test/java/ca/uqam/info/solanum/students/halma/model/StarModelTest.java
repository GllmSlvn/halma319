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

  @Test
  public void getNeighboursTest() {
    Model model = this.getModel(2);
    Board board = model.getBoard();
    Set<Field> allFields = board.getAllFields();
    Assert.assertFalse("allFields should not be empty", allFields.isEmpty());
    Field referenceField = allFields.iterator().next();
    Set<Field> neighbours = board.getNeighbours(referenceField);
    for (Field f : neighbours) {
      Assert.assertTrue(
          "the Field should be a valid neighbour",
          f.x() >= referenceField.x() - 1 && f.x() <= referenceField.x() + 1 &&
              f.y() >= referenceField.y() - 2 && f.y() <= referenceField.y() + 2
      );
    }
  }

  @Test
  public void getNeighboursSpecificCase() {
    Model model = this.getModel(2);
    Board board = model.getBoard();
    Field referenceField = new Field(2, 4);
    Set<Field> expectedNeighbours = new HashSet<>();
    expectedNeighbours.add(new Field(2, 2));
    expectedNeighbours.add(new Field(3, 3));
    expectedNeighbours.add(new Field(3, 5));
    expectedNeighbours.add(new Field(2, 6));
    expectedNeighbours.add(new Field(1, 5));
    Set<Field> actualNeighbours = board.getNeighbours(referenceField);
    Assert.assertEquals("the returned neighbours was not those expected",
        expectedNeighbours, actualNeighbours);
  }

  @Test
  public void getExtendedNeighbours() {
    Model model = this.getModel(2);
    Board board = model.getBoard();
    Field referenceField = new Field(2, 4);
    Field neighbour = new Field(3, 3);
    Field expectedExtentedNeighbours = new Field(4, 2);
    Field actualExtendedNeighbour = board.getExtendedNeighbour(referenceField, neighbour);
    Assert.assertEquals("the returned extended neighbours was not expected",
        expectedExtentedNeighbours, actualExtendedNeighbour);
  }
}
