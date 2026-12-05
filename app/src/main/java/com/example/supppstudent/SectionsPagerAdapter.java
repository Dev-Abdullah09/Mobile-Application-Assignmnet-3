package com.example.supppstudent;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class SectionsPagerAdapter extends FragmentStateAdapter {
    public SectionsPagerAdapter(@NonNull FragmentActivity activity){ super(activity); }
    @NonNull @Override public Fragment createFragment(int position){ return RecordsFragment.newInstance(position); }
    @Override public int getItemCount(){ return 3; }
}
