package com.example.pregatiretest3;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editare);


        final SarcinaDAO dao=SarcinaDatabase.getInstance(this).sarcinaDAO();

        int id=getIntent().getIntExtra("id", -1);
        final Sarcina s=dao.getById(id);

        final EditText etTitle = findViewById(R.id.caloiu_diana_et_title);
        final EditText etUserId = findViewById(R.id.caloiu_diana_et_userid);
        final CheckBox cbCompleted = findViewById(R.id.caloiu_diana_cb_completed);
        final RatingBar rbPrioritate = findViewById(R.id.caloiu_diana_rb_prioritate);
        Button btnSalveaza = findViewById(R.id.caloiu_diana_btn_salveaza);

        etTitle.setText(s.getTitle());
        etUserId.setText(String.valueOf(s.getUserId()));
        cbCompleted.setChecked(s.isCompleted());
        rbPrioritate.setRating(s.getPrioritate());

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int userId;
                try{
                    userId=Integer.parseInt(etUserId.getText().toString().trim());
                }catch (NumberFormatException e){
                    Toast.makeText(EditareActivity.this, R.string.toast_userid_invalid, Toast.LENGTH_SHORT).show();
                    return;
                }

                s.setTitle(etTitle.getText().toString().trim());
                s.setUserId(userId);
                s.setCompleted(cbCompleted.isChecked());
                s.setPrioritate(rbPrioritate.getRating());

                dao.update(s);

                Toast.makeText(EditareActivity.this, R.string.toast_modificat, Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();
            }
        });
    }
}