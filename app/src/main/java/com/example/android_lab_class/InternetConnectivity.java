package com.example.android_lab_class;

import android.os.AsyncTask;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;

public class InternetConnectivity extends AppCompatActivity {

    private static final String TAG = "InternetConnectivity";

    private EditText nameEdit;
    private EditText emailEdit;
    private TextView resultTv;
    private Button submitBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.internet_connectivity);

        nameEdit = findViewById(R.id.name_edit);
        emailEdit = findViewById(R.id.email_edit);
        resultTv = findViewById(R.id.result);
        submitBtn = findViewById(R.id.submit);

        submitBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameEdit.getText().toString().trim();
                String email = emailEdit.getText().toString().trim();

                if (name.isEmpty() || email.isEmpty()) {
                    Toast.makeText(InternetConnectivity.this, "Please enter both name and email", Toast.LENGTH_SHORT).show();
                    return;
                }

                new RegisterTask().execute("register", name, email);
            }
        });
    }

    private class RegisterTask extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... params) {
            String urlRegister = "https://abajifartech.com/mad/insert_data.php";
            String operation = params[0];
            String name = params[1];
            String email = params[2];

            if ("register".equals(operation)) {
                try {
                    URL url = new URL(urlRegister);

                    HttpURLConnection connection = (HttpURLConnection) url.openConnection();
                    connection.setRequestMethod("POST");
                    connection.setDoOutput(true);
                    connection.setDoInput(true);
                    connection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
                    connection.setConnectTimeout(10000);
                    connection.setReadTimeout(10000);

                    String postData = "name=" + URLEncoder.encode(name, "UTF-8") +
                            "&email=" + URLEncoder.encode(email, "UTF-8");

                    OutputStream outputStream = connection.getOutputStream();
                    outputStream.write(postData.getBytes("UTF-8"));
                    outputStream.flush();
                    outputStream.close();

                    BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                    StringBuilder response = new StringBuilder();
                    String line;

                    while ((line = reader.readLine()) != null) {
                        response.append(line);
                    }

                    reader.close();
                    connection.disconnect();

                    return response.toString();

                } catch (Exception e) {
                    Log.e(TAG, "Error posting data", e);
                    return "Error: " + e.getMessage();
                }
            }

            return null;
        }
        @Override
        protected void onPostExecute(String result) {
            if (result != null) {
                resultTv.setText(result);
            } else {
                resultTv.setText("Error posting data");
            }
        }
    }
}
