package application;

/**
 * A driver class that sets up the MVC framework and begins the application.
 */
public class Driver {

  /**
   * The entry point for the calculator.
   * 
   * @param args ignored - could be used to choose which view to load in future?
   * @throws InvalidExpression when the expression cannot be evaluated
   * @throws EmptyStackException when stack used to store values is empty
   * @throws BadTypeException when wrong data types are used
   */
  public static void main(String[] args)
      throws InvalidExpression, BadTypeException, EmptyStackException {
    ViewInterface view = new CalcView();

    CalcModel model = new CalcModel();

    view = CalcView.getInstance();

    // Initialises Controller
    new CalcController(model, view);

    // All ready so begin the interface.
    view.startView();
  }
}
