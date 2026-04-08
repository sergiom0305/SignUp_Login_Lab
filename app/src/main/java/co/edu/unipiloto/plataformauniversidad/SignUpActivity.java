package co.edu.unipiloto.plataformauniversidad;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.Toast;
import android.widget.EditText;
import java.util.Calendar;
import androidx.appcompat.app.AppCompatActivity;

public class SignUpActivity extends AppCompatActivity {

    Spinner spinner;
    EditText fecha;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up);

        spinner = findViewById(R.id.spinnerRoles);
        fecha = findViewById(R.id.fecha);

        String[] roles = {"Comprador", "Estación de servicio", "Distribuidor"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                roles
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    public void registrar(View v){

        String f = fecha.getText().toString();

        if(f.isEmpty()){
            Toast.makeText(this, "Ingrese fecha", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            int año = Integer.parseInt(f.substring(0,4));
            int mes = Integer.parseInt(f.substring(5,7)) - 1;
            int dia = Integer.parseInt(f.substring(8,10));

            Calendar fechaNacimiento = Calendar.getInstance();
            fechaNacimiento.set(año, mes, dia);

            Calendar hoy = Calendar.getInstance();

            int edad = hoy.get(Calendar.YEAR) - fechaNacimiento.get(Calendar.YEAR);

            if(hoy.get(Calendar.DAY_OF_YEAR) < fechaNacimiento.get(Calendar.DAY_OF_YEAR)){
                edad--;
            }

            if(edad < 18){
                Toast.makeText(this, "Debe ser mayor de 18 años", Toast.LENGTH_SHORT).show();
                return;
            }

        } catch (Exception e){
            Toast.makeText(this, "Formato inválido (YYYY-MM-DD)", Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(this, "Usuario registrado correctamente", Toast.LENGTH_SHORT).show();
    }
}