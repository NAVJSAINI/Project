package src; 
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class BankAppFX extends Application {

    private BankSystem bank;
    private CheckingAccount currentAccount;

    private Label lblHolder = new Label("Holder: -");
    private Label lblAccountNum = new Label("Account #: -");
    private Label lblBalance = new Label("Balance: $0.00");

    private ObservableList<String> txList = FXCollections.observableArrayList();

    @Override
    public void start(Stage primaryStage) {
        bank = new BankSystem();

        // Scene 1: Create Account
        GridPane createPane = new GridPane();
        createPane.setPadding(new Insets(20));
        createPane.setHgap(10);
        createPane.setVgap(10);

        TextField tfName = new TextField();
        TextField tfInitial = new TextField();

        createPane.add(new Label("Account Holder Name:"), 0, 0);
        createPane.add(tfName, 1, 0);
        createPane.add(new Label("Initial Balance:"), 0, 1);
        createPane.add(tfInitial, 1, 1);

        Button btnCreate = new Button("Create Account");
        createPane.add(btnCreate, 1, 2);

        Scene createScene = new Scene(createPane, 420, 180);

        // Scene 2: Main Dashboard
        VBox dash = new VBox(12);
        dash.setPadding(new Insets(18));
        dash.setAlignment(Pos.TOP_LEFT);

        HBox infoRow = new HBox(12, lblHolder, lblAccountNum, lblBalance);
        infoRow.setAlignment(Pos.CENTER_LEFT);

        HBox actionRow = new HBox(10);
        TextField tfAmount = new TextField();
        tfAmount.setPromptText("Amount");
        tfAmount.setPrefWidth(120);

        Button btnDeposit = new Button("Deposit");
        Button btnWithdraw = new Button("Withdraw");
        Button btnShowTx = new Button("Show Transactions");
        Button btnBack = new Button("Log out / New Account");

        actionRow.getChildren().addAll(new Label("Amount:"), tfAmount, btnDeposit, btnWithdraw, btnShowTx, btnBack);

        ListView<String> lvTransactions = new ListView<>(txList);
        lvTransactions.setPrefHeight(200);

        dash.getChildren().addAll(infoRow, actionRow, new Label("Recent Transactions:"), lvTransactions);
        Scene dashScene = new Scene(dash, 700, 360);

        // Event: Create account
        btnCreate.setOnAction(e -> {
            String name = tfName.getText().trim();
            String initS = tfInitial.getText().trim();
            if (name.isEmpty()) {
                showAlert(Alert.AlertType.ERROR, "Validation error", "Please enter an account holder name.");
                return;
            }
            double initial;
            try {
                initial = Double.parseDouble(initS);
                if (initial < 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Validation error", "Please enter a valid non-negative initial balance.");
                return;
            }
            currentAccount = bank.createCheckingAccount(name, initial);
            // record initial deposit as transaction if > 0
            if (initial > 0) {
                Transaction tx = new Transaction(bank.getNextTransactionId(), "Deposit", initial, currentAccount.getAccountNumber());
                bank.recordTransaction(tx);
            }
            updateDashboard();
            tfName.clear();
            tfInitial.clear();
            primaryStage.setScene(dashScene);
        });

        // Event: Deposit (one of required events)
        btnDeposit.setOnAction(e -> {
            if (!ensureAccountSelected()) { return; }
            String s = tfAmount.getText().trim();
            double amt;
            try {
                amt = Double.parseDouble(s);
                if (amt <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input error", "Enter a valid positive amount for deposit.");
                return;
            }
            boolean ok = currentAccount.deposit(amt);
            if (ok) {
                Transaction tx = new Transaction(bank.getNextTransactionId(), "Deposit", amt, currentAccount.getAccountNumber());
                bank.recordTransaction(tx);
                txList.add(0, tx.toString());
                updateDashboard();
                tfAmount.clear();
            } else {
                showAlert(Alert.AlertType.ERROR, "Deposit failed", "Deposit amount must be greater than zero.");
            }
        });

        // Event: Withdraw (another required event)
        btnWithdraw.setOnAction(e -> {
            if (!ensureAccountSelected()) { return; }
            String s = tfAmount.getText().trim();
            double amt;
            try {
                amt = Double.parseDouble(s);
                if (amt <= 0) throw new NumberFormatException();
            } catch (NumberFormatException ex) {
                showAlert(Alert.AlertType.ERROR, "Input error", "Enter a valid positive amount for withdrawal.");
                return;
            }
            boolean success = currentAccount.withdraw(amt);
            if (success) {
                Transaction tx = new Transaction(bank.getNextTransactionId(), "Withdrawal", amt, currentAccount.getAccountNumber());
                bank.recordTransaction(tx);
                txList.add(0, tx.toString());
                updateDashboard();
                tfAmount.clear();
            } else {
                showAlert(Alert.AlertType.ERROR, "Withdrawal denied", "Insufficient funds or invalid amount.");
            }
        });

        // Event: Show transaction details in a dialog
        btnShowTx.setOnAction(e -> {
            if (!ensureAccountSelected()) return;
            Stage txStage = new Stage();
            txStage.setTitle("Transactions for Account " + currentAccount.getAccountNumber());
            ListView<String> txView = new ListView<>();
            for (Transaction t : bank.listTransactions(currentAccount.getAccountNumber())) {
                txView.getItems().add(0, t.toString());
            }
            txView.setPrefSize(600, 400);
            Scene s = new Scene(new VBox(txView), 600, 400);
            txStage.setScene(s);
            txStage.show();
        });

        // Event: Log out / go back to create account
        btnBack.setOnAction(e -> {
            currentAccount = null;
            txList.clear();
            lblHolder.setText("Holder: -");
            lblAccountNum.setText("Account #: -");
            lblBalance.setText("Balance: $0.00");
            primaryStage.setScene(createScene);
        });

        primaryStage.setTitle("Bank Account Simulator");
        primaryStage.setScene(createScene);
        primaryStage.show();
    }

    private void updateDashboard() {
        if (currentAccount != null) {
            lblHolder.setText("Holder: " + currentAccount.getAccountHolderName());
            lblAccountNum.setText("Account #: " + currentAccount.getAccountNumber());
            lblBalance.setText(String.format("Balance: $%.2f", currentAccount.getBalance()));
            // refresh txList from bank
            txList.clear();
            for (Transaction t : bank.listTransactions(currentAccount.getAccountNumber())) {
                txList.add(0, t.toString());
            }
        }
    }

    private boolean ensureAccountSelected() {
        if (currentAccount == null) {
            showAlert(Alert.AlertType.ERROR, "No account", "Please create or load an account first.");
            return false;
        }
        return true;
    }

    private void showAlert(Alert.AlertType type, String title, String text) {
        Alert a = new Alert(type);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(text);
        a.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
