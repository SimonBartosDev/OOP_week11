package com.example.soccermanager;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class SoccerAdapter<T extends SoccerEntity> extends RecyclerView.Adapter<SoccerAdapter.SoccerViewHolder> {

    private List<T> items;
    private List<T> allItems;
    private Consumer<T> onItemClickListener;

    public SoccerAdapter(List<T> items) {
        this.items = new ArrayList<>(items);
        this.allItems = new ArrayList<>(items);
    }

    public void setOnItemClickListener(Consumer<T> listener) {
        this.onItemClickListener = listener;
    }

    @NonNull
    @Override
    public SoccerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_soccer_entity, parent, false);
        return new SoccerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SoccerViewHolder holder, int position) {
        T item = items.get(position);

        if (item instanceof Team) {
            Team team = (Team) item;
            holder.textTitle.setText(team.getName());
            holder.textSubtitle.setText(team.getCountry() + " • " + team.getLeague());
            holder.textDetail.setText("Stadium: " + team.getStadium() + " | Founded: " + team.getFoundedYear());
        } else if (item instanceof Player) {
            Player player = (Player) item;
            holder.textTitle.setText(player.getName() + " #" + player.getJerseyNumber());
            holder.textSubtitle.setText(player.getPosition() + " • " + player.getTeam());
            holder.textDetail.setText("Age: " + player.getAge() + " | " + player.getNationality());
        } else if (item instanceof Match) {
            Match match = (Match) item;
            holder.textTitle.setText(match.getHomeTeam() + " vs " + match.getAwayTeam());
            holder.textSubtitle.setText("Score: " + match.getScore() + " • " + match.getLeague());
            holder.textDetail.setText(match.getDate() + " | " + match.getVenue());
        }

        holder.itemView.setOnClickListener(v -> {
            if (onItemClickListener != null) {
                onItemClickListener.accept(item);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public void filterItems(Predicate<T> predicate) {
        items = allItems.stream()
                .filter(predicate)
                .collect(Collectors.toList());
        notifyDataSetChanged();
    }

    public void sortItems(Comparator<T> comparator) {
        items.sort(comparator);
        notifyDataSetChanged();
    }

    public void resetFilter() {
        items = new ArrayList<>(allItems);
        notifyDataSetChanged();
    }

    static class SoccerViewHolder extends RecyclerView.ViewHolder {
        TextView textTitle;
        TextView textSubtitle;
        TextView textDetail;

        SoccerViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitle = itemView.findViewById(R.id.text_title);
            textSubtitle = itemView.findViewById(R.id.text_subtitle);
            textDetail = itemView.findViewById(R.id.text_detail);
        }
    }
}