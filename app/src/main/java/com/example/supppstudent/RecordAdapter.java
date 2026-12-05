package com.example.supppstudent;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.PopupMenu;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class RecordAdapter extends RecyclerView.Adapter<RecordAdapter.Holder> {
    public interface Actions { void edit(Record record); void delete(Record record); }
    private final List<Record> items; private final Actions actions;
    public RecordAdapter(List<Record> items, Actions actions) { this.items=items; this.actions=actions; }
    @NonNull @Override public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new Holder(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_record,parent,false));
    }
    @Override public void onBindViewHolder(@NonNull Holder h, int position) {
        Record r=items.get(position); h.name.setText(r.name); h.detail.setText(r.detail);
        h.itemView.setOnLongClickListener(v -> { android.widget.PopupMenu m=new android.widget.PopupMenu(v.getContext(),v); m.getMenuInflater().inflate(R.menu.subject_context_menu,m.getMenu()); m.setOnMenuItemClickListener(item -> { if(item.getItemId()==R.id.context_edit) actions.edit(r); else if(item.getItemId()==R.id.context_delete) actions.delete(r); return true; }); m.show(); return true; });
        h.more.setOnClickListener(v -> { PopupMenu menu=new PopupMenu(v.getContext(),h.more); menu.getMenuInflater().inflate(R.menu.subject_context_menu,menu.getMenu()); menu.setOnMenuItemClickListener(item -> { if(item.getItemId()==R.id.context_edit) actions.edit(r); else if(item.getItemId()==R.id.context_delete) actions.delete(r); return true; }); menu.show(); });
    }
    @Override public int getItemCount(){ return items.size(); }
    static class Holder extends RecyclerView.ViewHolder {
        TextView name,detail; ImageButton more;
        Holder(View v){ super(v); name=v.findViewById(R.id.tvName); detail=v.findViewById(R.id.tvDetail); more=v.findViewById(R.id.btnMore); }
    }
}
