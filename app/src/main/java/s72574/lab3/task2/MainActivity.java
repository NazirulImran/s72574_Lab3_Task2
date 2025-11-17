package s72574.lab3.task2;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    private EditText edtName; //input field for user name
    private Button btnHello; //button to say hello to the user
    private TextView txtResult;//output field to show "Hello + name + !"
    private int clickCount = 0;//counter starts at 0
    private Button btnCount; //button to count clicks
    private TextView txtCount; //output field to show number of clicks


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //connect to activity_main.xml
        setContentView(R.layout.activity_main);

// Link UI objects
        //link to xml layout
        edtName = findViewById(R.id.edtName);
        btnHello = findViewById(R.id.btnHello);
        txtResult = findViewById(R.id.txtResult);
        btnCount = findViewById(R.id.btnCount);
        txtCount = findViewById(R.id.txtCount);


// Attach Java Event Listener

        //set click listener for Say Hello Button
        btnHello.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                //get user's name from edtName
                String name = edtName.getText().toString().trim();

                //if no name is entered, show error message
                if (name.isEmpty()) {
                    Toast.makeText(MainActivity.this,
                            "Please enter your name",
                            Toast.LENGTH_SHORT).show();
                } else {
                    //display greeting message
                    txtResult.setText("Hello," + name + "!");
                }
            }
        });

        //set click listener for Count Clicks Button
        btnCount.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                //increase the count
                clickCount++;

                //update TextView (Output for number of clicks)
                txtCount.setText("Clicks: " + clickCount);

                //show message when clicks reaches 5
                if (clickCount == 5) {
                    Toast.makeText(MainActivity.this, "You Clicked 5 Times!", Toast.LENGTH_SHORT).show();

                }


        }

        });

    }
}
