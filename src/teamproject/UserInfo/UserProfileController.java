package teamproject.UserInfo;

import java.util.Arrays;
import java.util.UUID;
import javafx.fxml.*;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.event.ActionEvent;
import teamproject.UserSession;

public class UserProfileController {

    @FXML private Label labUUID;
    @FXML private Label labUsername;
    @FXML private Label labPassword;
    @FXML private Label labFirstName;
    @FXML private Label labLastName;
    @FXML private Label labEmail;
    @FXML private Button btEditProfile;
    @FXML private Button btDeleteProfile;

    private UserProfileRepository userRepository = new UserProfileRepository();
    private UserInfo currUser;

    public void initialize() {
        String sessionUuidStr = UserSession.getInstance().getCurrentUser().getUuid();
        UUID loggedInUuid = UUID.fromString(sessionUuidStr);
        loadUserProfile(loggedInUuid);
    }

    public void loadUserProfile(UUID targetUuid) {
        this.currUser = userRepository.findbyUUID(targetUuid);
        
        if(this.currUser != null) {
            labUUID.setText(currUser.getUuid().toString());
            labUsername.setText(currUser.getUsername());
            
            int passlength = currUser.getPassword().length();
            char[] carray = new char[passlength];
            Arrays.fill(carray, '*');
            String hiddenPass = new String(carray);
            labPassword.setText(hiddenPass);
            
            labFirstName.setText(currUser.getFirstName());
            labLastName.setText(currUser.getLastName());
            labEmail.setText(currUser.getEmail());
        } else {
            System.err.println("Failed to load user data.");
        }
    }

    @FXML
    public void handleEditProfile(ActionEvent e) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("UpdateProfile.fxml"));
            Parent editRoot = loader.load();
            UpdateProfileController editController = loader.getController();
            editController.initData(this.currUser);
            Stage stage = (Stage) ((javafx.scene.Node) e.getSource()).getScene().getWindow();
            stage.setScene(new Scene(editRoot));
            stage.setTitle("Edit User Profile");
            stage.show();
        } catch (Exception ev) {
            System.err.println("Failed to load Edit screen.");
            ev.printStackTrace();
        }
    }

    @FXML
    public void handleDeleteProfile(ActionEvent e) {
        // Implementation logic for profile deletion
    }
}
