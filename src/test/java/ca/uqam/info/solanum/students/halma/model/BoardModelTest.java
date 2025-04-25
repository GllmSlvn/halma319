package ca.uqam.info.solanum.students.halma.model;

import ca.uqam.info.solanum.inf2050.f24halma.model.Board;
import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelInitializationException;
import ca.uqam.info.solanum.students.halma.controller.StarModelFactory;
import java.util.HashSet;
import java.util.Set;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class BoardModelTest {

  private Model model;
  private Board board;
  Set<Field> allFields;

  public Model getModel(int baseSize) {
    return new StarModelFactory().createModel(baseSize, new String[] {"Max", "Maram", "Mathew", "Bob", "Bill", "Billy"});
  }

  @Before
  public void setUp() {
    model = this.getModel(2);
    board = model.getBoard();
    allFields = board.getAllFields();
  }

  @Test
  public void testNeighbours() {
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
  public void testNeighboursSpecificCase() {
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
  public void testExtendedNeighbours() {
    Field referenceField = new Field(2, 4);
    Field neighbour = new Field(3, 3);
    Field expectedExtentedNeighbours = new Field(4, 2);
    Field actualExtendedNeighbour = board.getExtendedNeighbour(referenceField, neighbour);
    Assert.assertEquals("the returned extended neighbours was not expected",
        expectedExtentedNeighbours, actualExtendedNeighbour);
  }

  @Test
  public void testHomeFieldsForPlayer4(){
    Set<Field> actualHomeFields = board.getHomeFieldsForPlayer(4);
    Set<Field> expectedHomeFields = new HashSet<>();
    expectedHomeFields.add(new Field(2, 10));
    expectedHomeFields.add(new Field(3, 11));
    expectedHomeFields.add(new Field(2, 12));
    Assert.assertEquals("The returned homeFields was not expected", expectedHomeFields, actualHomeFields);
  }

  @Test
  public void testHomeFieldsForPlayer5(){
    Set<Field> actualHomeFields = board.getHomeFieldsForPlayer(5);
    Set<Field> expectedHomeFields = new HashSet<>();
    expectedHomeFields.add(new Field(2, 2));
    expectedHomeFields.add(new Field(3, 1));
    expectedHomeFields.add(new Field(2, 0));
    Assert.assertEquals("The returned homeFields was not expected", expectedHomeFields, actualHomeFields);
  }

  @Test
  public void testAllHomeField(){
    Set<Field> actualAllHomeFields = board.getAllHomeFields();
    Set<Field> expectedAllHomeFields = new HashSet<>();
    expectedAllHomeFields.add(new Field(1,5));
    expectedAllHomeFields.add(new Field(0,6));
    expectedAllHomeFields.add(new Field(1,7));
    expectedAllHomeFields.add(new Field(6,0));
    expectedAllHomeFields.add(new Field(6,2));
    expectedAllHomeFields.add(new Field(5,1));
    expectedAllHomeFields.add(new Field(6,10));
    expectedAllHomeFields.add(new Field(5,11));
    expectedAllHomeFields.add(new Field(6,12));
    expectedAllHomeFields.add(new Field(2,2));
    expectedAllHomeFields.add(new Field(3,1));
    expectedAllHomeFields.add(new Field(2,0));
    expectedAllHomeFields.add(new Field(7,7));
    expectedAllHomeFields.add(new Field(8,6));
    expectedAllHomeFields.add(new Field(7,5));
    expectedAllHomeFields.add(new Field(2,10));
    expectedAllHomeFields.add(new Field(3,11));
    expectedAllHomeFields.add(new Field(2,12));
    Assert.assertEquals("The returned list of all homeFields was not expected", expectedAllHomeFields, actualAllHomeFields);
  }

  @Test
  public void testTargetFieldsForPlayer(){
    Set<Field> actualTargetFields = board.getTargetFieldsForPlayer(0);
    Set<Field> expectedTargetFields = new HashSet<>();
    expectedTargetFields.add(new Field(7, 5));
    expectedTargetFields.add(new Field(8, 6));
    expectedTargetFields.add(new Field(7, 7));
    Assert.assertEquals("The returned targetFields was not expected", expectedTargetFields, actualTargetFields);
  }

  @Test (expected = FieldException.class)
  public void testNonSenseNeighbour(){
    Field field = new Field(0, 0);
    board.getNeighbours(field);
  }

  @Test (expected = FieldException.class)
  public void testNonSenseExtendedNeighbour(){
    Field field = new Field(0, 6);
    Field neighbour = new Field(4, 6);
    board.getExtendedNeighbour(field, neighbour);
  }

  @Test
  public void testOutOfBoundExtendedNeighbour(){
    Field field = new Field(3, 5);
    Field neighbour = new Field(2, 4);
    Assert.assertEquals("The returned extended neighbour should be null", board.getExtendedNeighbour(field, neighbour), null);
  }
}
