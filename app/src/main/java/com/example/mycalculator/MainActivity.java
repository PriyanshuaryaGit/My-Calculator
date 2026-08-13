package com.example.mycalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;


public class MainActivity extends AppCompatActivity implements View.OnClickListener{
  ;

    TextView result_tv, solution_tv;
    MaterialButton btn_c, btn_open_bracket, btn_close_bracket, btn_divide;
    MaterialButton btn_7, btn_8, btn_9, btn_multiply, btn_4, btn_5, btn_6, btn_plus, btn_1, btn_2, btn_3, btn_minus;
    MaterialButton btn_ac, btn_0, btn_dot, btn_equals;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


        result_tv = findViewById(R.id.result_tv);
        solution_tv = findViewById(R.id.solution_tv);


        assignId(btn_c, R.id.btn_c);
        assignId(btn_open_bracket, R.id.btn_open_bracket);
        assignId(btn_close_bracket, R.id.btn_close_bracket);
        assignId(btn_divide, R.id.btn_divide);
        assignId(btn_7, R.id.btn_7);
        assignId(btn_8, R.id.btn_8);
        assignId(btn_9, R.id.btn_9);
        assignId(btn_multiply, R.id.btn_multiply);
        assignId(btn_4, R.id.btn_4);
        assignId(btn_5, R.id.btn_5);
        assignId(btn_6, R.id.btn_6);
        assignId(btn_plus, R.id.btn_plus);
        assignId(btn_1, R.id.btn_1);
        assignId(btn_2, R.id.btn_2);
        assignId(btn_3, R.id.btn_3);
        assignId(btn_minus, R.id.btn_minus);
        assignId(btn_ac, R.id.btn_ac);
        assignId(btn_0, R.id.btn_0);
        assignId(btn_dot, R.id.btn_dot);
        assignId(btn_equals, R.id.btn_equals);




    }

    void assignId(MaterialButton btn, int id){
            btn = findViewById(id);
        btn.setOnClickListener(this);

    }




    @Override
    public void onClick(View v) {
           MaterialButton button = (MaterialButton) v;
           String buttonText = button.getText().toString();
//           solution_tv.setText(buttonText);       // buttons testing line

        String dataCalculate = solution_tv.getText().toString();



        //   All Clear (AC)
            if(buttonText.equals("AC")){
                  solution_tv.setText("");
                  result_tv.setText("0");
                  return;
            }

            // Equals
            if(buttonText.equals("=")){
                solution_tv.setText(result_tv.getText());
                return ;
            }

            if(buttonText.equals("C")){
                if(!dataCalculate.isEmpty()){
                    // Remove the last character from solution_tv
                    dataCalculate = dataCalculate.substring(0, dataCalculate.length()-1);
                }

            }else{
                // Concatenation
                dataCalculate = dataCalculate + button.getText();


            }

           solution_tv.setText(dataCalculate);


            // calculating the final result
            String finalResult = getResult(dataCalculate);

            if(!finalResult.equals("Error")){
                result_tv.setText(finalResult);
            }

    }

   String getResult(String data){
        try {
            Expression expression = new ExpressionBuilder(data).build();
            double result = expression.evaluate();

            return String.valueOf(result);

        }
        catch(Exception e){
            return "Error";
        }


  }




  }

