package com.example.myprojectadisak;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
public class MainActivity extends AppCompatActivity {
    EditText inputEquation;
    EditText inputX;
    Button btnSolve;
    Button btnDelete;
    TextView textAnswer;
    TextView textSteps;
    LimitSolver solver;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        inputEquation = findViewById(R.id.inputEquation);
        inputX = findViewById(R.id.inputX);
        btnSolve = findViewById(R.id.btnSolve);
        btnDelete = findViewById(R.id.btnDelete);
        textAnswer = findViewById(R.id.textAnswer);
        textSteps = findViewById(R.id.textSteps);
        solver = new LimitSolver();
        btnSolve.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String equation =
                        inputEquation.getText().toString();
                String sx =
                        inputX.getText().toString();
                if (equation.isEmpty() || sx.isEmpty()) {
                    Toast.makeText(
                            MainActivity.this,
                            "กรอกข้อมูลให้ครบ",
                            Toast.LENGTH_SHORT
                    ).show();
                    return;
                }
                try {
                    double x = Double.parseDouble(sx);
                    double answer = solver.solve(equation, x);
                    textAnswer.setText("คำตอบ = " + answer);
                    textSteps.setText(
                            solver.getSteps(equation, x)
                    );
                } catch (Exception e) {
                    textAnswer.setText("สมการผิด");
                    textSteps.setText("");
                }
            }
        });
        btnDelete.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                inputEquation.setText("");
                inputX.setText("");
                textAnswer.setText("");
                textSteps.setText("");
                Toast.makeText(
                        MainActivity.this,
                        "ล้างข้อมูลแล้ว",
                        Toast.LENGTH_SHORT
                ).show();
            }
        });
    }}