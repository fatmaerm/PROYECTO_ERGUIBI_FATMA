package com.fatma.proyecto.controller;

import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.ResourceBundle;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Controller;

import com.fatma.proyecto.config.StageManager;
import com.fatma.proyecto.modelo.Cirujano;
import com.fatma.proyecto.modelo.Empleado;
import com.fatma.proyecto.modelo.Enfermeria;
import com.fatma.proyecto.modelo.Secretariado;
import com.fatma.proyecto.services.EmpleadoService;
import com.fatma.proyecto.view.FxmlView;

import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.PasswordField;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.util.Callback;


@Controller
public class UserController implements Initializable {

	@FXML
	private Button btnLogout;

	@FXML
	private Label userId;

	@FXML
	private TextField firstName;

	@FXML
	private TextField lastName;
	
	@FXML
	private TextField nifnie;
	@FXML
	private ComboBox<String> cbRole;

	@FXML
	private TextField email;

	@FXML
	private PasswordField password;

	@FXML
	private Button reset;

	@FXML
	private Button saveUser;

	@FXML
	private TableView<Empleado> userTable;

	@FXML
	private TableColumn<Empleado, Long> colUserId;

	@FXML
	private TableColumn<Empleado, String> colFirstName;

	@FXML
	private TableColumn<Empleado, String> colLastName;
	@FXML
	private TableColumn<Empleado, String> colRole;

	@FXML
	private TableColumn<Empleado, String> colEmail;

	@FXML
	private TableColumn<Empleado, Boolean> colEdit;

	@FXML
	private MenuItem deleteUsers;

	@Lazy
	@Autowired
	private StageManager stageManager;

	@Autowired
	private EmpleadoService userService;
	
	private ObservableList<Empleado> userList = FXCollections.observableArrayList();
	private ObservableList<String> roles = FXCollections.observableArrayList("SECRETARIADO", "ENFERMERIA", "CIRUJANO");


	@FXML
	private void exit(ActionEvent event) {
		Platform.exit();
	}

	/**
	 * Logout and go to the login page
	 */
	@FXML
	private void logout(ActionEvent event) throws IOException {
		stageManager.switchScene(FxmlView.LOGIN);
	}

	@FXML
	void reset(ActionEvent event) {
		clearFields();
	}

	@FXML
	private void saveUser(ActionEvent event) {

		if (validate("First Name", getFirstName(), "[a-zA-Z]+") && validate("Last Name", getLastName(), "[a-zA-Z]+")
				&& emptyValidation("Role", getRole() == null) 
				&& emptyValidation("NIF/NIE", getNifnie().isEmpty())) {

			if (userId.getText() == null || userId.getText().isEmpty() ) {
				if (validate("Email", getEmail(), "[a-zA-Z0-9][a-zA-Z0-9._]*@[a-zA-Z0-9]+([.][a-zA-Z]+)+")
						&& emptyValidation("Password", getPassword().isEmpty())) {

					Empleado user = new Empleado();
					if ("ENFERMERIA".equals(getRole())) {
						user = new Enfermeria();
					} else if ("CIRUJANO".equals(getRole())) {
						user = new Cirujano();
					} else {
						user = new Secretariado();
					}
					
					user.setNombre(getFirstName());
					user.setApellidos(getLastName());
					user.setEmail(getEmail());
					user.setUsername(getEmail());
					user.setPassword(getPassword());
					user.setNifnie(getNifnie());
					Empleado newUser = userService.save(user);

					saveAlert(newUser);
					
					clearFields();   
	                loadUserDetails();
				}

			} else {
				Empleado user = userService.find(Long.parseLong(userId.getText()));
				user.setNombre(getFirstName());
				user.setApellidos(getLastName());
				user.setNifnie(getNifnie());
			    user.setEmail(getEmail());
			    user.setUsername(getEmail());     
			    user.setPassword(getPassword());
				
				Empleado updatedUser = userService.update(user);
				updateAlert(updatedUser);
				
				clearFields();
				loadUserDetails();
			}

		}

	}

	@FXML
	private void deleteUsers(ActionEvent event) {
		List<Empleado> users = userTable.getSelectionModel().getSelectedItems();
        
		 if (users.isEmpty()) {
		        Alert warn = new Alert(AlertType.WARNING);
		        warn.setTitle("Aviso");
		        warn.setHeaderText(null);
		        warn.setContentText("Selecciona primero un empleado de la tabla.");
		        warn.showAndWait();
		        return;
		    }
 
		Alert alert = new Alert(AlertType.CONFIRMATION);
		alert.setTitle("Confirmar borrado");
		alert.setHeaderText(null);
		alert.setContentText("¿Seguro que quieres eliminar el empleado seleccionado?");
		Optional<ButtonType> action = alert.showAndWait();

		if (action.isPresent() && action.get() == ButtonType.OK) {
	        userService.deleteInBatch(new ArrayList<>(users));
	    }

		loadUserDetails();
	}

	private void clearFields() {
		userId.setText(null);
		firstName.clear();
		lastName.clear();
		cbRole.getSelectionModel().clearSelection();
		email.clear();
		password.clear();
		nifnie.clear();
	}

	private void saveAlert(Empleado user) {

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("User saved successfully.");
		alert.setHeaderText(null);
		alert.setContentText("The user " + user.getNombre() + " " + user.getApellidos() + " has been created and \n"
				+ " id is " + user.getId() + ".");
		alert.showAndWait();
	}

	private void updateAlert(Empleado user) {

		Alert alert = new Alert(AlertType.INFORMATION);
		alert.setTitle("User updated successfully.");
		alert.setHeaderText(null);
		alert.setContentText("The user " + user.getNombre() + " " + user.getApellidos() + " has been updated.");
		alert.showAndWait();
	}


	public String getFirstName() {
		return firstName.getText();
	}

	public String getLastName() {
		return lastName.getText();
	}
	
	public String getNifnie() {
	    return nifnie.getText();
	}
	public String getRole() {
		return cbRole.getSelectionModel().getSelectedItem();
	}

	public String getEmail() {
		return email.getText();
	}

	public String getPassword() {
		return password.getText();
	}

	@Override
	public void initialize(URL location, ResourceBundle resources) {

		cbRole.setItems(roles);

		userTable.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);

		setColumnProperties();

		// Add all users into table
		loadUserDetails();
		
		
	}

	/*
	 * Set All userTable column properties
	 */
	private void setColumnProperties() {
		/*
		 * Override date format in table
		 * colDOB.setCellFactory(TextFieldTableCell.forTableColumn(new
		 * StringConverter<LocalDate>() { String pattern = "dd/MM/yyyy";
		 * DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(pattern);
		 * 
		 * @Override public String toString(LocalDate date) { if (date != null) { return
		 * dateFormatter.format(date); } else { return ""; } }
		 * 
		 * @Override public LocalDate fromString(String string) { if (string != null &&
		 * !string.isEmpty()) { return LocalDate.parse(string, dateFormatter); } else {
		 * return null; } } }));
		 */

		colUserId.setCellValueFactory(new PropertyValueFactory<>("id"));
		colFirstName.setCellValueFactory(new PropertyValueFactory<>("nombre"));
		colLastName.setCellValueFactory(new PropertyValueFactory<>("apellidos"));
		colRole.setCellValueFactory(new PropertyValueFactory<>("rol"));
		colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
		colEdit.setCellFactory(cellFactory);
	}
	Callback<TableColumn<Empleado, Boolean>, TableCell<Empleado, Boolean>> cellFactory = new Callback<TableColumn<Empleado, Boolean>, TableCell<Empleado, Boolean>>() {
		@Override
		public TableCell<Empleado, Boolean> call(final TableColumn<Empleado, Boolean> param) {
			final TableCell<Empleado, Boolean> cell = new TableCell<Empleado, Boolean>() {
				Image imgEdit = new Image(getClass().getResourceAsStream("/imagenes/edit.png"));
				final Button btnEdit = new Button();

				@Override
				public void updateItem(Boolean check, boolean empty) {
					super.updateItem(check, empty);
					if (empty) {
						setGraphic(null);
						setText(null);
					} else {
						btnEdit.setOnAction(e -> {
							Empleado user = getTableView().getItems().get(getIndex());
							updateUser(user);
						});

						btnEdit.setStyle("-fx-background-color: transparent;");
						ImageView iv = new ImageView();
						iv.setImage(imgEdit);
						iv.setPreserveRatio(true);
						iv.setSmooth(true);
						iv.setCache(true);
						btnEdit.setGraphic(iv);

						setGraphic(btnEdit);
						setAlignment(Pos.CENTER);
						setText(null);
					}
				}

				private void updateUser(Empleado user) {
					userId.setText(Long.toString(user.getId()));
					firstName.setText(user.getNombre());
					lastName.setText(user.getApellidos());
					nifnie.setText(user.getNifnie());
					email.setText(user.getEmail());
				    password.setText(user.getPassword());
				    cbRole.getSelectionModel().select(user.getRol());
				}
			};
			return cell;
		}
	};

	/*
	 * Add All users to observable list and update table
	 */
	private void loadUserDetails() {
		userList.clear();
		userList.addAll(userService.findAll());

		userTable.setItems(userList);
	}

	/*
	 * Validations
	 */
	private boolean validate(String field, String value, String pattern) {
		if (!value.isEmpty()) {
			Pattern p = Pattern.compile(pattern);
			Matcher m = p.matcher(value);
			if (m.find() && m.group().equals(value)) {
				return true;
			} else {
				validationAlert(field, false);
				return false;
			}
		} else {
			validationAlert(field, true);
			return false;
		}
	}

	private boolean emptyValidation(String field, boolean empty) {
		if (!empty) {
			return true;
		} else {
			validationAlert(field, true);
			return false;
		}
	}

	private void validationAlert(String field, boolean empty) {
		Alert alert = new Alert(AlertType.WARNING);
		alert.setTitle("Validation Error");
		alert.setHeaderText(null);
		if (field.equals("Role"))
			alert.setContentText("Please Select " + field);
		else {
			if (empty)
				alert.setContentText("Please Enter " + field);
			else
				alert.setContentText("Please Enter Valid " + field);
		}
		alert.showAndWait();
	}
}
