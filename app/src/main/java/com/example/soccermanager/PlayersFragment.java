package com.example.soccermanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class PlayersFragment extends Fragment {

    private SoccerAdapter<Player> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        PlayerRepository playerRepository = new PlayerRepository();
        DataProvider dataProvider = new DataProvider();

        // Lambda with forEach
        dataProvider.createSamplePlayers().forEach(player -> playerRepository.add(player));

        adapter = new SoccerAdapter<>(playerRepository.getAll());

        adapter.setOnItemClickListener(player ->
                Toast.makeText(getContext(), player.getName() + " - " + player.getPosition(), Toast.LENGTH_SHORT).show()
        );

        recyclerView.setAdapter(adapter);
        return view;
    }

    public void filterData(String query) {
        if (adapter == null) return;
        if (query == null || query.isEmpty()) {
            adapter.resetFilter();
        } else {
            String q = query.toLowerCase();
            adapter.filterItems(player ->
                    player.getName().toLowerCase().contains(q) ||
                    player.getTeam().toLowerCase().contains(q) ||
                    player.getPosition().toLowerCase().contains(q) ||
                    player.getNationality().toLowerCase().contains(q)
            );
        }
    }

    public void sortByName() {
        if (adapter != null) adapter.sortItems((p1, p2) -> p1.getName().compareToIgnoreCase(p2.getName()));
    }

    public void sortByAge() {
        if (adapter != null) adapter.sortItems((p1, p2) -> Integer.compare(p1.getAge(), p2.getAge()));
    }

    public void sortByNumber() {
        if (adapter != null) adapter.sortItems((p1, p2) -> Integer.compare(p1.getJerseyNumber(), p2.getJerseyNumber()));
    }
}