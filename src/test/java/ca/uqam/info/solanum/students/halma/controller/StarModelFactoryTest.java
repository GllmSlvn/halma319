package ca.uqam.info.solanum.students.halma.controller;

import ca.uqam.info.solanum.inf2050.f24halma.controller.AbstractStarModelFactoryTest;
import ca.uqam.info.solanum.inf2050.f24halma.controller.ModelFactory;
import ca.uqam.info.solanum.inf2050.f24halma.model.Model;

/**
   * This class must be implemented by students.
   */
  public class StarModelFactoryTest extends AbstractStarModelFactoryTest {

    @Override
    public ModelFactory getModelFactory() {

      // TODO: Provide new Model factory object (your implementation).
      // Example (your factory constructor may be different)

      return new StarModelFactory();
    }
  }



