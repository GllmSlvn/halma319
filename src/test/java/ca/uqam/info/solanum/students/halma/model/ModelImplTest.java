package ca.uqam.info.solanum.students.halma.model;


import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ModelImplTest {
  private ModelImpl model;
  private Field validField;
  private Field invalidField;

  @Before
  public void setUp() {
    String[] players = {"Player1", "Player2"};
    model = new ModelImpl(4, players); // Assuming baseSize of 4
    validField= model.getBoard().getAllFields().iterator().next(); // Get a valid field from the board
    invalidField= new Field(100, 100); // Assuming this is outside the board

  }

  @Test
  public void testOccupyFieldValidCase() throws FieldException {
    model.occupyField(0, validField);
    assertTrue(model.getPlayerFields(0).contains(validField));
  }

  @Test(expected = FieldException.class)
  public void testOccupyFieldInvalidPlayerIndex() throws FieldException {
    model.occupyField(-1, validField);
  }

  @Test(expected = FieldException.class)
  public void testOccupyFieldInvalidField() throws FieldException {
    model.occupyField(0, invalidField);
  }

  @Test(expected = FieldException.class)
  public void testOccupyFieldAlreadyOccupied() throws FieldException {
    model.occupyField(0, validField);
    model.occupyField(1, validField);
  }

  @Test
  public void testClearFieldValidCase() throws ModelAccessConsistencyException {
    model.occupyField(0, validField);
    model.clearField(validField);
    assertFalse(model.getPlayerFields(0).contains(validField));
  }

  @Test(expected = ModelAccessConsistencyException.class)
  public void testClearFieldNotOccupied() throws ModelAccessConsistencyException {
    model.clearField(validField);
  }

  @Test
  public void testClearFieldOccupiedByDifferentPlayer() throws FieldException {
    model.occupyField(0, validField);
    model.clearField(validField);
    assertFalse(model.getPlayerFields(1).contains(validField));
  }


  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testImpossibleNegativeCurrentPlayer() {
    model.setCurrentPlayer(-1);
  }



}
