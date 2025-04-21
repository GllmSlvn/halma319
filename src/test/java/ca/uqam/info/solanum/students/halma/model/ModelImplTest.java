package ca.uqam.info.solanum.students.halma.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import static org.junit.Assert.assertTrue;

import ca.uqam.info.solanum.inf2050.f24halma.model.Field;
import ca.uqam.info.solanum.inf2050.f24halma.model.FieldException;
import ca.uqam.info.solanum.inf2050.f24halma.model.ModelAccessConsistencyException;
import org.junit.Before;
import org.junit.Test;

public class ModelImplTest {
  private ModelImpl model;
  private Field validField;
  private Field invalidField;

  @Before
  public void setUp() {
    String[] players = {"Player1", "Player2"};
    model = new ModelImpl(4, players);
    validField = model.getBoard().getAllFields().iterator().next();
    invalidField = new Field(100, 100);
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

  @Test(expected = ModelAccessConsistencyException.class)
  public void testOccupyFieldAlreadyOccupied() throws FieldException {
    model.occupyField(0, validField);
    model.occupyField(1, validField);
  }

  @Test
  public void testClearFieldValidCase() throws FieldException {
    model.occupyField(0, validField);
    model.clearField(validField);
    assertFalse(model.getPlayerFields(0).contains(validField));
  }

  @Test(expected = ModelAccessConsistencyException.class)
  public void testClearFieldNotOccupied() throws FieldException {
    model.clearField(validField);
  }

  @Test
  public void testClearFieldOccupiedByDifferentPlayer() throws FieldException {
    model.occupyField(0, validField);
    model.clearField(validField);
    assertFalse(model.getPlayerFields(1).contains(validField));
  }

  @Test(expected = FieldException.class)
  public void testIsClearInvalidField() throws FieldException {
    Field invalidField = new Field(100, 100);
    model.isClear(invalidField);
  }

  @Test
  public void testEqualsWithNull() {
    ModelImpl model = new ModelImpl(4, new String[] {"Player1", "Player2"});
    assertFalse(model.equals(null));
  }

  @Test
  public void testEqualsWithSameObject() {
    ModelImpl model = new ModelImpl(4, new String[] {"Player1", "Player2"});
    assertTrue(model.equals(model));
  }

  @Test
  public void testEqualsWithDifferentClass() {
    ModelImpl model = new ModelImpl(4, new String[] {"Player1", "Player2"});
    Object differentObject = new Object();
    assertFalse(model.equals(differentObject));
  }

  @Test
  public void testHashCodeConsistency() {
    ModelImpl model = new ModelImpl(4, new String[] {"Player1", "Player2"});
    int initialHashCode = model.hashCode();
    assertEquals(initialHashCode, model.hashCode());
  }

  @Test
  public void testHashCodeEqualObjects() {
    ModelImpl model1 = new ModelImpl(4, new String[] {"Player1", "Player2"});
    ModelImpl model2 = new ModelImpl(4, new String[] {"Player1", "Player2"});
    assertEquals(model1.hashCode(), model2.hashCode());
  }

  @Test
  public void testHashCodeDifferentBaseSize() {
    ModelImpl model1 = new ModelImpl(4, new String[] {"Player1", "Player2"});
    ModelImpl model2 = new ModelImpl(5, new String[] {"Player1", "Player2"});
    assertNotEquals(model1.hashCode(), model2.hashCode());
  }

  @Test
  public void testHashCodeDifferentPlayers() {
    ModelImpl model1 = new ModelImpl(4, new String[] {"Player1", "Player2"});
    ModelImpl model2 = new ModelImpl(4, new String[] {"Player3", "Player4"});
    assertNotEquals(model1.hashCode(), model2.hashCode());
  }

  @Test
  public void testHashCodeDifferentNumberOfPlayers() {
    ModelImpl model1 = new ModelImpl(4, new String[] {"Player1", "Player2"});
    ModelImpl model2 = new ModelImpl(4, new String[] {"Player1", "Player2", "Player3"});
    assertNotEquals(model1.hashCode(), model2.hashCode());
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testImpossibleNegativeCurrentPlayer() {
    model.setCurrentPlayer(-1);
  }

  @Test(
      expected = ModelAccessConsistencyException.class
  )
  public void testImpossiblePositiveCurrentPlayer() {
    model.setCurrentPlayer(2);
  }
}

