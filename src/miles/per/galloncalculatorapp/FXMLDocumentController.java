package miles.per.galloncalculatorapp;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.beans.value.ObservableValue;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
/**
 *
 * @author Ciberspinner
 */
public class FXMLDocumentController {
    
    @FXML
    private Label gallonsUsedLabel;

    @FXML
    private TextField gallonsUsedTextField;

    @FXML
    private Label milesDrivenLabel;

    @FXML
    private TextField milesDrivenTextField;

    @FXML
    private TextField milesPerGallonTextField;

    @FXML
    void calculateMilesPerGallonButtonPressed(ActionEvent event) {
    try {
        int milesDriven = getMilesDriven(milesDrivenTextField);
        int gallonsUsed = getGallonsUsed(gallonsUsedTextField);
        double mpg = (double)milesDriven/gallonsUsed;
        milesPerGallonTextField.setText(String.valueOf(mpg));

    } catch (NumberFormatException ex) {
        gallonsUsedTextField.setText("Enter amount");
        gallonsUsedTextField.selectAll();
        gallonsUsedTextField.requestFocus();
        milesDrivenTextField.setText("Enter amount");
        milesDrivenTextField.selectAll();
        milesDrivenTextField.requestFocus();
        }
    }
     private int getMilesDriven(TextField milesDrivenTextField) {
        int milesDriven = Integer.parseInt(milesDrivenTextField.getText().trim());
        return milesDriven;
    } 
     private int getGallonsUsed(TextField gallonsUsedTextField) {
         int gallonsUsed = Integer.parseInt(gallonsUsedTextField.getText().trim());
         return gallonsUsed;
     }
}
