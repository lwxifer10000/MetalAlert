package ro.metalalert;
import android.app.*;import android.os.*;import android.widget.*;import android.content.*;import androidx.work.*;import java.util.concurrent.TimeUnit;
public class MainActivity extends Activity {
 public void onCreate(Bundle b){super.onCreate(b); LinearLayout l=new LinearLayout(this);l.setOrientation(1);l.setPadding(32,48,32,32);setContentView(l);
 TextView t=new TextView(this);t.setText("MetalAlert\nAur • Argint • Platină • Paladiu");t.setTextSize(25);l.addView(t);
 TextView s=new TextView(this);s.setText("Tavex / Avangard Gold\nVerificare: 60 minute\nReducere minimă: 5%\nBuget nelimitat");l.addView(s);
 TextView status=new TextView(this);l.addView(status);
 Button refresh=new Button(this);refresh.setText("Verifică acum");l.addView(refresh);
 Constraints c=new Constraints.Builder().setRequiredNetworkType(NetworkType.CONNECTED).build();
 WorkManager wm=WorkManager.getInstance(this);
 wm.enqueueUniquePeriodicWork("monitor",ExistingPeriodicWorkPolicy.KEEP,new PeriodicWorkRequest.Builder(ScanWorker.class,60,TimeUnit.MINUTES).setConstraints(c).build());
 refresh.setOnClickListener(v->{wm.enqueueUniqueWork("manual",ExistingWorkPolicy.KEEP,new OneTimeWorkRequest.Builder(ScanWorker.class).setConstraints(c).build());status.setText("Verificare solicitată");});
 if(Build.VERSION.SDK_INT>=33 && checkSelfPermission("android.permission.POST_NOTIFICATIONS")!=0)requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"},1);
 new Handler().postDelayed(new Runnable(){public void run(){if(isFinishing())return;status.setText(getSharedPreferences("history",0).getString("status","Nicio verificare finalizată"));new Handler().postDelayed(this,3000);}},1000);
 }
}