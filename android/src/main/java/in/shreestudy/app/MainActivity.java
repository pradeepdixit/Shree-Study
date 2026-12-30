package in.shreestudy.app;
import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.net.Uri;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.widget.*;
import android.view.ViewGroup;
public class MainActivity extends Activity {
 private static final String SITE="https://pradeepdixit.github.io/Shree-Study/";
 @Override public void onCreate(Bundle b){super.onCreate(b);
  LinearLayout root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setGravity(Gravity.CENTER);root.setPadding(32,45,32,45);root.setBackgroundColor(Color.rgb(244,246,240));
  TextView title=new TextView(this);title.setText("श्री अध्ययन\nShree Study");title.setTextSize(34);title.setGravity(Gravity.CENTER);title.setTypeface(Typeface.DEFAULT,Typeface.BOLD);title.setTextColor(Color.rgb(18,56,75));root.addView(title);
  TextView description=new TextView(this);description.setText("कक्षा 6 और 7 • वीडियो • डायरी • अध्ययन रिपोर्ट\nClasses 6 & 7 • Lessons • Diary • Reports");description.setTextSize(17);description.setGravity(Gravity.CENTER);description.setPadding(0,18,0,28);root.addView(description);
  Button start=new Button(this);start.setText("अध्ययन शुरू करें / Open Study");start.setAllCaps(false);start.setOnClickListener(v->openStudy());root.addView(start,new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,ViewGroup.LayoutParams.WRAP_CONTENT));
  TextView note=new TextView(this);note.setText("Google Login की सुरक्षा के लिए Chrome या आपका डिफ़ॉल्ट ब्राउज़र खुलेगा।\nFree web app launcher — internet required.");note.setTextSize(14);note.setGravity(Gravity.CENTER);note.setPadding(0,22,0,0);root.addView(note);setContentView(root);
 }
 private void openStudy(){try{startActivity(new Intent(Intent.ACTION_VIEW,Uri.parse(SITE)));}catch(Exception e){Toast.makeText(this,"Please install a browser / ब्राउज़र स्थापित करें",Toast.LENGTH_LONG).show();}}
}
