package nhn.ntech.mynoteapp.presentation.utils;

import androidx.recyclerview.widget.RecyclerView;

public interface ItemTouchHelperListener {
    void onSwipe(RecyclerView.ViewHolder viewHolder);
}
