package dev.flondy.furzkissen;

import android.app.Activity;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;



public class MainActivity extends Activity
{
	public MediaPlayer mp;  
    public Button audio1;  
    
    /** Called when the activity is first created. */
    @Override
    public void onCreate(Bundle savedInstanceState)
	{
        super.onCreate(savedInstanceState);
        gotToMain();
    }
	
	public void gotToMain () {
		setContentView(R.layout.main);
		audio1 = (Button) findViewById(R.id.furzButton); 
	}
	
	public void dev (View view) {
		setContentView(R.layout.flondy);
	}

    public void other (View view) {
		setContentView(R.layout.othersound);
	}
    
    public void back (View view) {
    	gotToMain();
    }
	
	public void fart (View view) {
        audio1.setOnClickListener(new OnClickListener() {  
				public void onClick(View v) {  
					mp = MediaPlayer.create(getApplicationContext(), R.raw.sound1);  
					mp.start();  
				}  
			}); 
	}
	}
