package com.example.supppstudent;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecordsFragment extends Fragment {
    private static final String ARG_PAGE="page";
    private StudentDbHelper db; private String table;
    public static RecordsFragment newInstance(int page){ RecordsFragment f=new RecordsFragment(); Bundle b=new Bundle(); b.putInt(ARG_PAGE,page); f.setArguments(b); return f; }
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater,@Nullable ViewGroup container,@Nullable Bundle savedInstanceState){
        View v=inflater.inflate(R.layout.fragment_list,container,false);
        int page=getArguments()==null?0:getArguments().getInt(ARG_PAGE,0);
        String title=page==0?"My Subjects":page==1?"Assignments":"Academic Overview";
        table=page==1?"assignments":"subjects"; db=new StudentDbHelper(requireContext());
        TextView heading=v.findViewById(R.id.tvSectionTitle), summary=v.findViewById(R.id.tvSummary);
        heading.setText(title);
        summary.setText(page==0?"Your registered courses. Long-press a row for item actions.":page==1?"Track deadlines and completion of your work.":"Your personal student workspace and academic records.");
        RecyclerView rv=v.findViewById(R.id.recyclerView); rv.setLayoutManager(new LinearLayoutManager(requireContext()));
        Button add=v.findViewById(R.id.btnAdd); add.setText(page==2?"Add a subject":"Add new "+(page==1?"assignment":"subject"));
        add.setOnClickListener(view -> showEditor(null));
        refresh(rv);
        return v;
    }
    private void refresh(RecyclerView rv){
        List<Record> records=db.getAll(table);
        rv.setAdapter(new RecordAdapter(records,new RecordAdapter.Actions(){
            @Override public void edit(Record r){ showEditor(r); }
            @Override public void delete(Record r){ new AlertDialog.Builder(requireContext()).setTitle("Delete item?").setMessage("This item will be removed from your local database.").setNegativeButton("Cancel",null).setPositiveButton("Delete",(d,w)->{db.delete(table,r.id); refresh(rv);}).show(); }
        }));
    }
    private void showEditor(Record record){
        LinearLayout box=new LinearLayout(requireContext()); box.setPadding(24,8,24,0); box.setOrientation(LinearLayout.VERTICAL);
        EditText name=new EditText(requireContext()); name.setHint("Name / title"); box.addView(name);
        EditText detail=new EditText(requireContext()); detail.setHint("Details (course code, deadline, status...)"); box.addView(detail);
        if(record!=null){name.setText(record.name);detail.setText(record.detail);}
        new AlertDialog.Builder(requireContext()).setTitle(record==null?"Add item":"Edit item").setView(box).setNegativeButton("Cancel",null).setPositiveButton("Save",(d,w)->{
            String n=name.getText().toString().trim(), de=detail.getText().toString().trim();
            if(n.isEmpty()){Toast.makeText(requireContext(),"Enter a title",Toast.LENGTH_SHORT).show();return;}
            if(record==null) db.add(table,n,de); else db.update(table,record.id,n,de);
            RecyclerView rv=requireView().findViewById(R.id.recyclerView); refresh(rv);
        }).show();
    }
    @Override public void onDestroy(){ if(db!=null) db.close(); super.onDestroy(); }
}
