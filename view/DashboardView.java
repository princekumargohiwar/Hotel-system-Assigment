package view;

import dao.*;
import model.*;

import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;

public class DashboardView {

    private BorderPane root;

    public DashboardView(javafx.stage.Stage stage) {

        root = new BorderPane();

        // ================= SIDEBAR =================
        VBox sidebar = new VBox(15);
        sidebar.setPadding(new Insets(20));
        sidebar.setPrefWidth(200);
        sidebar.setStyle("-fx-background-color:#2c3e50;");

        Label title = new Label("Hotel Admin");
        title.setStyle("-fx-text-fill:white; -fx-font-size:18px; -fx-font-weight:bold;");

        Button customersBtn = createSidebarButton("Customers");
        Button roomsBtn = createSidebarButton("Rooms");
        Button bookingBtn = createSidebarButton("Bookings");
        Button logoutBtn = createSidebarButton("Logout");

        sidebar.getChildren().addAll(title, customersBtn, roomsBtn, bookingBtn, logoutBtn);

        root.setLeft(sidebar);
        root.setStyle("-fx-background-color:#ecf0f1;");

        // Default view
        root.setCenter(customerPage());

        customersBtn.setOnAction(e -> root.setCenter(customerPage()));
        roomsBtn.setOnAction(e -> root.setCenter(roomPage()));
        bookingBtn.setOnAction(e -> root.setCenter(bookingPage()));

        logoutBtn.setOnAction(e -> {
            LoginView login = new LoginView(stage);
            stage.setScene(new javafx.scene.Scene(login.getView(), 900, 600));
        });
    }

    // ================= BUTTON STYLE =================
    private Button createSidebarButton(String text) {
        Button btn = new Button(text);
        btn.setMaxWidth(Double.MAX_VALUE);
        btn.setStyle("-fx-background-color:transparent; -fx-text-fill:white;");

        btn.setOnMouseEntered(e -> btn.setStyle("-fx-background-color:#34495e; -fx-text-fill:white;"));
        btn.setOnMouseExited(e -> btn.setStyle("-fx-background-color:transparent; -fx-text-fill:white;"));

        return btn;
    }

    // ================= CUSTOMER PAGE =================
    private VBox customerPage() {

        CustomerDAO dao = new CustomerDAO();

        GridPane form = createFormGrid();

        TextField name = new TextField();
        TextField phone = new TextField();
        TextField address = new TextField();
        TextField age = new TextField();
        ComboBox<String> gender = new ComboBox<>();
        gender.getItems().addAll("Male", "Female");

        form.add(new Label("Name:"), 0, 0);
        form.add(name, 1, 0);
        form.add(new Label("Phone:"), 0, 1);
        form.add(phone, 1, 1);
        form.add(new Label("Address:"), 0, 2);
        form.add(address, 1, 2);
        form.add(new Label("Age:"), 0, 3);
        form.add(age, 1, 3);
        form.add(new Label("Gender:"), 0, 4);
        form.add(gender, 1, 4);

        Button addBtn = new Button("Add Customer");
        addBtn.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");

        Label error = new Label();

        TableView<Customer> table = new TableView<>();

        table.getColumns().addAll(
                col("ID", "id"),
                col("Name", "name"),
                col("Phone", "phone"),
                col("Address", "address"),
                col("Age", "age"),
                col("Gender", "gender")
        );

        table.setItems(FXCollections.observableArrayList(dao.getAllCustomers()));

        addBtn.setOnAction(e -> {

            String result = validateCustomer(
                    name.getText(),
                    phone.getText(),
                    address.getText(),
                    age.getText(),
                    gender.getValue()
            );

            if (!result.equals("OK")) {
                error.setStyle("-fx-text-fill:red;");
                error.setText(result);
                return;
            }

            Customer c = new Customer();
            c.setName(name.getText());
            c.setPhone(phone.getText());
            c.setAddress(address.getText());
            c.setAge(Integer.parseInt(age.getText()));
            c.setGender(gender.getValue());

            dao.addCustomer(c);
            table.setItems(FXCollections.observableArrayList(dao.getAllCustomers()));

            error.setStyle("-fx-text-fill:green;");
            error.setText("Customer added successfully");

            name.clear();
            phone.clear();
            address.clear();
            age.clear();
            gender.setValue(null);
        });

        return createCard("Customer Management", form, addBtn, error, table);
    }

    // ================= ROOM PAGE =================
    private VBox roomPage() {

        RoomDAO dao = new RoomDAO();

        GridPane form = createFormGrid();

        TextField roomNo = new TextField();
        TextField capacity = new TextField();
        TextField floor = new TextField();

        form.add(new Label("Room Number:"), 0, 0);
        form.add(roomNo, 1, 0);
        form.add(new Label("Capacity:"), 0, 1);
        form.add(capacity, 1, 1);
        form.add(new Label("Floor:"), 0, 2);
        form.add(floor, 1, 2);

        Button addBtn = new Button("Add Room");
        addBtn.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");

        TableView<Room> table = new TableView<>();

        table.getColumns().addAll(
                col("ID", "id"),
                col("Room Number", "roomNumber"),
                col("Capacity", "capacity"),
                col("Floor", "floor"),
                col("Status", "status")
        );

        table.setItems(FXCollections.observableArrayList(dao.getAllRooms()));

        addBtn.setOnAction(e -> {
            Room r = new Room();
            r.setRoomNumber(roomNo.getText());
            r.setCapacity(Integer.parseInt(capacity.getText()));
            r.setFloor(Integer.parseInt(floor.getText()));
            r.setStatus("AVAILABLE");

            dao.addRoom(r);
            table.setItems(FXCollections.observableArrayList(dao.getAllRooms()));

            roomNo.clear();
            capacity.clear();
            floor.clear();
        });

        return createCard("Room Management", form, addBtn, null, table);
    }

    // ================= BOOKING PAGE =================
    private VBox bookingPage() {

        BookingDAO bookingDAO = new BookingDAO();
        CustomerDAO customerDAO = new CustomerDAO();
        RoomDAO roomDAO = new RoomDAO();

        GridPane form = createFormGrid();

        ComboBox<Customer> customerBox = new ComboBox<>();
        customerBox.setItems(FXCollections.observableArrayList(customerDAO.getAllCustomers()));

        ComboBox<Room> roomBox = new ComboBox<>();
        roomBox.setItems(FXCollections.observableArrayList(roomDAO.getAllRooms()));

        DatePicker checkIn = new DatePicker();
        DatePicker checkOut = new DatePicker();

        form.add(new Label("Customer:"), 0, 0);
        form.add(customerBox, 1, 0);
        form.add(new Label("Room:"), 0, 1);
        form.add(roomBox, 1, 1);
        form.add(new Label("Check In:"), 0, 2);
        form.add(checkIn, 1, 2);
        form.add(new Label("Check Out:"), 0, 3);
        form.add(checkOut, 1, 3);

        Button bookBtn = new Button("Book Room");
        bookBtn.setStyle("-fx-background-color:#3498db; -fx-text-fill:white;");

        TableView<Booking> table = new TableView<>();

        table.getColumns().addAll(
                col("ID", "id"),
                col("Customer", "customerName"),
                col("Room", "roomNumber"),
                col("Check In", "checkIn"),
                col("Check Out", "checkOut")
        );

        table.setItems(FXCollections.observableArrayList(bookingDAO.getAllBookings()));

        bookBtn.setOnAction(e -> {

            Booking b = new Booking();
            b.setCustomerId(customerBox.getValue().getId());
            b.setRoomId(roomBox.getValue().getId());
            b.setCheckIn(java.sql.Date.valueOf(checkIn.getValue()));
            b.setCheckOut(java.sql.Date.valueOf(checkOut.getValue()));

            bookingDAO.bookRoom(b);

            table.setItems(FXCollections.observableArrayList(bookingDAO.getAllBookings()));
        });

        return createCard("Booking Management", form, bookBtn, null, table);
    }

    // ================= VALIDATION =================
    private String validateCustomer(String name, String phone, String address,
                                    String age, String gender) {

        if (name == null || name.trim().isEmpty()) return "Name is required";
        if (!name.matches("[a-zA-Z ]+")) return "Name must contain only letters";

        if (phone == null || phone.trim().isEmpty()) return "Phone is required";
        if (!phone.matches("\\d{7,15}")) return "Phone must be 7–15 digits";

        if (address == null || address.trim().isEmpty()) return "Address is required";

        if (age == null || age.trim().isEmpty()) return "Age is required";
        try {
            int a = Integer.parseInt(age);
            if (a <= 0 || a > 120) return "Enter valid age";
        } catch (Exception e) {
            return "Age must be number";
        }

        if (gender == null) return "Select gender";

        return "OK";
    }
    

    // ================= COMMON =================
    private GridPane createFormGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        return grid;
    }

    private <T> TableColumn<T, ?> col(String title, String property) {
        TableColumn<T, Object> c = new TableColumn<>(title);
        c.setCellValueFactory(new PropertyValueFactory<>(property));
        return c;
    }

    private VBox createCard(String titleText, GridPane form, Button button, Label error, TableView<?> table) {

        Label title = new Label(titleText);
        title.setStyle("-fx-font-size:18px; -fx-font-weight:bold;");

        VBox card = new VBox(15, title, form, button);

        if (error != null) card.getChildren().add(error);
        card.getChildren().add(table);

        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color:white;" +
                "-fx-background-radius:10;" +
                "-fx-effect:dropshadow(gaussian, rgba(0,0,0,0.1),10,0,0,5);"
        );

        VBox wrapper = new VBox(card);
        wrapper.setPadding(new Insets(20));

        return wrapper;
    }

    public Parent getView() {
        return root;
    }
}