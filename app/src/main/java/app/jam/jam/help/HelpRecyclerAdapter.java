package app.jam.jam.help;

import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import app.jam.jam.R;
import app.jam.jam.data.Constants;
import app.jam.jam.data.HelpItem;

/**
 * Shows a list of questions. Tapping a question shows or hides its answer.
 */
public class HelpRecyclerAdapter extends RecyclerView.Adapter<HelpRecyclerAdapter.HelpViewHolder> {

    private final List<HelpItem> data;
    private final SparseBooleanArray expandState = new SparseBooleanArray();

    public HelpRecyclerAdapter(final List<HelpItem> data) {
        this.data = data;
    }

    @NonNull
    @Override
    public HelpViewHolder onCreateViewHolder(@NonNull final ViewGroup parent, final int viewType) {
        final HelpViewHolder holder = new HelpViewHolder(LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_help_format, parent, false));
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                toggle(holder);
            }
        });
        return holder;
    }

    @Override
    public void onBindViewHolder(@NonNull final HelpViewHolder holder, final int position) {
        final HelpItem item = data.get(position);
        final boolean expanded = expandState.get(position);
        holder.question_textView.setText(item.getQuestion());
        holder.answer_textView.setText(item.getAnswer());
        holder.answer_textView.setVisibility(expanded ? View.VISIBLE : View.GONE);
        // Stop any animation left from the item this view showed before
        holder.arrowLayout.animate().cancel();
        holder.arrowLayout.setRotation(expanded ? 180f : 0f);
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    /**
     * Shows the answer if it's hidden, otherwise hides it.
     *
     * @param holder the holder of the tapped item
     */
    private void toggle(final HelpViewHolder holder) {
        final int position = holder.getBindingAdapterPosition();
        if (position == RecyclerView.NO_POSITION) {
            return;
        }
        final boolean expanded = !expandState.get(position);
        expandState.put(position, expanded);
        holder.answer_textView.setVisibility(expanded ? View.VISIBLE : View.GONE);
        holder.arrowLayout.animate()
                .rotation(expanded ? 180f : 0f)
                .setDuration(Constants.HELP_TOGGLE_ANIMATION_DURATION);
    }

    public static class HelpViewHolder extends RecyclerView.ViewHolder {

        public final TextView question_textView, answer_textView;
        public final View arrowLayout;

        public HelpViewHolder(@NonNull View itemView) {
            super(itemView);

            question_textView = itemView.findViewById(R.id.question_textView);
            answer_textView = itemView.findViewById(R.id.answer_textView);
            arrowLayout = itemView.findViewById(R.id.help_expand_button);
        }
    }

}
