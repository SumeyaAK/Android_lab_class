package com.example.android_lab_class;

import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class ContactActivity extends AppCompatActivity {
    Button btsave, btview, btupdate, deletebutton;
    EditText name, phonenumber, contactid;
    TextView txtview;
    ArrayAdapter<String> adapter;
    ListView listView;
    List<Contact> contacts;
    List<String> myarraylist;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact);

        DatabaseHandler db = new DatabaseHandler(this);
        btsave = findViewById(R.id.save);
        btview = findViewById(R.id.view);
        btupdate = findViewById(R.id.update);
        deletebutton = findViewById(R.id.deletebutton);
        name = findViewById(R.id.name);
        phonenumber = findViewById(R.id.phonenumber);
        contactid = findViewById(R.id.contactid);

        name.requestFocus();
        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        txtview = findViewById(R.id.textv);
        listView = findViewById(R.id.mobile_list);

        btsave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!name.getText().toString().equals("") && !phonenumber.getText().toString().equals("")) {
                    db.addContact(new Contact(name.getText().toString(), phonenumber.getText().toString()));
                    Toast.makeText(getApplicationContext(), "Insert successful", Toast.LENGTH_LONG).show();
                    clearFields();
                } else {
                    Toast.makeText(getApplicationContext(), "Please fill empty fields!", Toast.LENGTH_LONG).show();
                }
            }
        });

        btview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                contacts = db.getAllContacts();
                myarraylist = new ArrayList<String>();
                for (Contact cn : contacts) {
                    myarraylist.add("Id: " + cn.getID() + " ,Name: " + cn.getName() + " ,Phone: " + cn.getPhoneNumber());
                }
                ArrayAdapter<String> arrayAdapter = new ArrayAdapter<>(
                        getApplicationContext(),
                        android.R.layout.simple_list_item_1,
                        myarraylist);
                listView.setAdapter(arrayAdapter);
            }
        });

        btupdate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (validate(name) || validate(phonenumber) || validate(contactid)) {
                    db.updatedata(contactid.getText().toString(),
                            name.getText().toString(), phonenumber.getText().toString());
                    Toast.makeText(getApplicationContext(), "Update successful", Toast.LENGTH_LONG).show();
                    clearFields();
                } else {
                    Toast.makeText(getApplicationContext(), "Please fill empty fields!", Toast.LENGTH_LONG).show();
                }
            }
        });

        deletebutton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (contactid.getText().toString().trim().length() > 0) {
                    db.deletedata(contactid.getText().toString());
                    Toast.makeText(getApplicationContext(), "Delete successful", Toast.LENGTH_LONG).show();
                    clearFields();
                } else {
                    Toast.makeText(getApplicationContext(), "Please fill ID field!", Toast.LENGTH_LONG).show();
                }
            }
        });
    }

    boolean validate(EditText text) {
        if (text.getText().toString().trim().length() > 0)
            return true;
        else
            return false;
    }

    private void clearFields() {
        name.setText("");
        phonenumber.setText("");
        contactid.setText("");
    }
}
