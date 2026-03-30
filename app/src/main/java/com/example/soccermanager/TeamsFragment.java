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

import java.util.List;

public class TeamsFragment extends Fragment {

    private SoccerAdapter<Team> adapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_list, container, false);
        RecyclerView recyclerView = view.findViewById(R.id.recycler_view);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        TeamRepository teamRepository = new TeamRepository();
        DataProvider dataProvider = new DataProvider();
        List<Team> sampleTeams = dataProvider.createSampleTeams();

        // Demonstrate custom iterator usage
        TeamIterator iterator = new TeamIterator(sampleTeams);
        while (iterator.hasNext()) {
            teamRepository.add(iterator.next());
        }

        adapter = new SoccerAdapter<>(teamRepository.getAll());

        // Lambda for click handling
        adapter.setOnItemClickListener(team ->
                Toast.makeText(getContext(), team.getName() + " - " + team.getFoundedYear(), Toast.LENGTH_SHORT).show()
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
            adapter.filterItems(team ->
                    team.getName().toLowerCase().contains(q) ||
                    team.getCountry().toLowerCase().contains(q) ||
                    team.getLeague().toLowerCase().contains(q)
            );
        }
    }

    public void sortByName() {
        if (adapter != null) adapter.sortItems((t1, t2) -> t1.getName().compareToIgnoreCase(t2.getName()));
    }

    public void sortByCountry() {
        if (adapter != null) adapter.sortItems((t1, t2) -> t1.getCountry().compareToIgnoreCase(t2.getCountry()));
    }

    public void sortByYear() {
        if (adapter != null) adapter.sortItems((t1, t2) -> Integer.compare(t1.getFoundedYear(), t2.getFoundedYear()));
    }
}