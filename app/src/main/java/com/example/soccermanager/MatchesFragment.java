package com.example.soccermanager;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view. View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MatchesFragment extends Fragment {

    private SoccerAdapter<Match> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        MatchRepository matchRepository = new MatchRepository();
        DataProvider dataProvider = new DataProvider();

        dataProvider.createSampleMatches().forEach(match -> matchRepository.add(match));

        adapter = new SoccerAdapter<>(matchRepository.getAll());

        adapter.setOnItemClickListener(match ->
                Toast.makeText(getContext(), match.getHomeTeam() + " " + match.getScore() + " " + match.getAwayTeam(), Toast.LENGTH_SHORT).show()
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
            adapter.filterItems(match ->
                    match.getHomeTeam().toLowerCase().contains(q) ||
                    match.getAwayTeam().toLowerCase().contains(q) ||
                    match.getLeague().toLowerCase().contains(q) ||
                    match.getVenue().toLowerCase().contains(q)
            );
        }
    }

    public void sortByDate() {
        if (adapter != null) adapter.sortItems((m1, m2) -> m1.getDate().compareTo(m2.getDate()));
    }

    public void sortByLeague() {
        if (adapter != null) adapter.sortItems((m1, m2) -> m1.getLeague().compareToIgnoreCase(m2.getLeague()));
    }

    public void sortByHomeTeam() {
        if (adapter != null) adapter.sortItems((m1, m2) -> m1.getHomeTeam().compareToIgnoreCase(m2.getHomeTeam()));
    }
}