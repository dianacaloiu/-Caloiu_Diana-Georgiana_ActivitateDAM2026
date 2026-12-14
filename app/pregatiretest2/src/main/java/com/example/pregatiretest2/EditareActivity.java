package com.example.pregatiretest2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditareActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editare);

        final FilmDAO dao=FilmDatabase.getInstance(this).filmDAO();

        int id=getIntent().getIntExtra("id", -1);
        final Film f=dao.getById(id);

        final EditText etTitlu = findViewById(R.id.caloiu_diana_et_titlu);
        final EditText etRegizor = findViewById(R.id.caloiu_diana_et_regizor);
        final EditText etAn = findViewById(R.id.caloiu_diana_et_an);
        final EditText etGen = findViewById(R.id.caloiu_diana_et_gen);
        final Switch swVazut = findViewById(R.id.caloiu_diana_sw_vazut);
        Button btnSalveaza = findViewById(R.id.caloiu_diana_btn_salveaza);

        etTitlu.setText(f.getTitlu());
        etRegizor.setText(f.getRegizor());
        etAn.setText(String.valueOf(f.getAn()));
        etGen.setText(f.getGen());
        swVazut.setChecked(f.isVazut());

        btnSalveaza.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int an;
                try{
                    an=Integer.parseInt(etAn.getText().toString().trim());
                }catch (NumberFormatException e){
                    Toast.makeText(EditareActivity.this, R.string.toast_an_invalid, Toast.LENGTH_SHORT).show();
                    return;
                }

                f.setTitlu(etTitlu.getText().toString().trim());
                f.setRegizor(etRegizor.getText().toString().trim());
                f.setAn(an);
                f.setGen(etGen.getText().toString().trim());
                f.setVazut(swVazut.isChecked());

                dao.update(f);
                Toast.makeText(EditareActivity.this, R.string.toast_modificat, Toast.LENGTH_SHORT).show();
                setResult(RESULT_OK);
                finish();

            }
        });

    }
}