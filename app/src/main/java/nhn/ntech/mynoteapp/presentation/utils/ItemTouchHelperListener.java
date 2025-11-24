package nhn.ntech.mynoteapp.presentation.utils;

import androidx.recyclerview.widget.RecyclerView;

public interface ItemTouchHelperListener {
    void onMove(RecyclerView.ViewHolder from, RecyclerView.ViewHolder to);
    void onSwipe(RecyclerView.ViewHolder viewHolder);
}
