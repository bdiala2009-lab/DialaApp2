package diala.b.dialaapp.viewPkg;
import android.util.Log;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import diala.b.dialaapp.R;
import diala.b.dialaapp.model.AppDataBase;
import diala.b.dialaapp.model.mySubjectTable.MySubject;
import diala.b.dialaapp.model.mySubjectTable.MySubjectQuery;

public class MainActivity extends AppCompatActivity {
    private Button btnCreateAccount;
    private Button btnLogIn;
    private static final String TAG = "LifecycleLab";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);

        // بناء قاعدة البيانات وارجاع مؤشر عليها
        AppDataBase db = AppDataBase.getDB(getApplicationContext());
        MySubjectQuery subjectQuery = db.getMySubjectQuery();
        MySubject s1 = new MySubject();
        s1.setTitle("Math");
        MySubject s2 = new MySubject();
        s2.title = "Computers";

        setContentView(R.layout.activity_main);
        Log.d(TAG, "MainActivity - onCreate: تم إنشاء النشاط");
        Toast.makeText(this, "Main: onCreate", Toast.LENGTH_SHORT).show();

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.LinearLayout), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // "Log In" button (id: btnRegisterScreen) opens SignInActivity
        btnLogIn = findViewById(R.id.btnRegisterScreen);
        btnLogIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, SignInActivity.class);
                startActivity(i);
            }
        });

        // "Create Account" button (id: btnAddTaskScreen) opens SignUpActivity
        btnCreateAccount = findViewById(R.id.btnAddTaskScreen);
        btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, SignUpActivity.class);
                startActivity(i);
            }
        });
    }

    // --- دوال تتبع دورة حياة النشاط (Lifecycle Methods) ---

    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "MainActivity - onStart: النشاط أصبح مرئياً");
        Toast.makeText(this, "Main: onStart", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "MainActivity - onResume: النشاط جاهز للتفاعل");
        Toast.makeText(this, "Main: onResume", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "MainActivity - onPause: النشاط فقد التركيز");
        Toast.makeText(this, "Main: onPause", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "MainActivity - onStop: النشاط أصبح غير مرئي");
        Toast.makeText(this, "Main: onStop", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "MainActivity - onDestroy: تم تدمير النشاط");
        Toast.makeText(this, "Main: onDestroy", Toast.LENGTH_SHORT).show();
    }

    @Override
    protected void onRestart() {
        super.onRestart();
        Log.d(TAG, "MainActivity - onRestart: إعادة تشغيل النشاط");
        Toast.makeText(this, "Main: onRestart", Toast.LENGTH_SHORT).show();
    }
}
