import javax.swing.SwingWorker;

public class Controller {

    private Model model;
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;

        view.loginBtn.addActionListener(e -> zaloguj());
    }

    private void zaloguj() {
        String user = view.userField.getText();
        String pass = new String(view.passField.getPassword());

        view.ustawStatus("Trwa weryfikacja danych...");
        view.loginBtn.setEnabled(false);

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() throws Exception {
                return model.walidujLogowanie(user, pass);
            }

            @Override
            protected void done() {
                try {
                    boolean wynik = get();

                    if (wynik) {
                        view.ustawStatus("Logowanie pomyślne!");
                    } else {
                        view.ustawStatus("Błędny login lub hasło!");
                    }

                } catch (Exception e) {
                    view.ustawStatus("Błąd: " + e.getMessage());
                }

                view.loginBtn.setEnabled(true);
            }

        }.execute();
    }
}
