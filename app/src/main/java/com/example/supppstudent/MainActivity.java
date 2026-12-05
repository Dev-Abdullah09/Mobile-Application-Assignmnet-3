package com.example.supppstudent;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {
    private DrawerLayout drawer;
    @Override protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState); setContentView(R.layout.activity_main);
        drawer=findViewById(R.id.drawerLayout);
        MaterialToolbar toolbar=findViewById(R.id.toolbar); setSupportActionBar(toolbar);
        toolbar.setNavigationOnClickListener(v->drawer.open());
        ViewPager2 pager=findViewById(R.id.viewPager); pager.setAdapter(new SectionsPagerAdapter(this));
        TabLayout tabs=findViewById(R.id.tabLayout);
        new TabLayoutMediator(tabs,pager,(tab,pos)->tab.setText(new String[]{"Home","Subjects","Assignments"}[pos])).attach();
        NavigationView nav=findViewById(R.id.navigationView);
        nav.setNavigationItemSelectedListener(item->{ int id=item.getItemId();
            if(id==R.id.nav_dashboard){pager.setCurrentItem(0,true); toast("Dashboard");}
            else if(id==R.id.nav_attendance) showInfo("Attendance","Attendance tracking section. Add your subject-wise present and absent records here.");
            else if(id==R.id.nav_profile) showInfo("My Profile","Student: Your Name\nProgram: Your Department\nSemester: Your Semester\nUpdate these details for your own profile.");
            else if(id==R.id.nav_settings) showInfo("Settings","SUPPP-STUDENT local application settings.");
            drawer.closeDrawers(); return true; });
    }
    @Override public boolean onCreateOptionsMenu(Menu menu){getMenuInflater().inflate(R.menu.options_menu,menu);return true;}
    @Override public boolean onOptionsItemSelected(@NonNull MenuItem item){
        if(item.getItemId()==R.id.action_refresh){ recreate(); return true; }
        if(item.getItemId()==R.id.action_settings){showInfo("Settings","Student application settings.");return true;}
        if(item.getItemId()==R.id.action_logout){startActivity(new Intent(this,LoginActivity.class));finish();return true;}
        return super.onOptionsItemSelected(item);
    }
    private void showInfo(String title,String message){new androidx.appcompat.app.AlertDialog.Builder(this).setTitle(title).setMessage(message).setPositiveButton("OK",null).show();}
    private void toast(String s){Toast.makeText(this,s,Toast.LENGTH_SHORT).show();}
}
