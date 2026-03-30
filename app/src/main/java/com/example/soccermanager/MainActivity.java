package com.example.soccermanager;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private ViewPagerAdapter viewPagerAdapter;
    private ViewPager2 viewPager;
    private final String[] tabTitles = {"Teams", "Players", "Matches"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        viewPager = findViewById(R.id.view_pager);
        TabLayout tabLayout = findViewById(R.id.tab_layout);
        EditText searchBar = findViewById(R.id.search_bar);

        viewPagerAdapter = new ViewPagerAdapter(this);
        viewPager.setAdapter(viewPagerAdapter);

        // Lambda in TabLayoutMediator
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> tab.setText(tabTitles[position])
        ).attach();

        searchBar.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                filterCurrentTab(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });
    }

    private void filterCurrentTab(String query) {
        int currentTab = viewPager.getCurrentItem();
        switch (currentTab) {
            case 0: viewPagerAdapter.getTeamsFragment().filterData(query); break;
            case 1: viewPagerAdapter.getPlayersFragment().filterData(query); break;
            case 2: viewPagerAdapter.getMatchesFragment().filterData(query); break;
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_sort, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        int currentTab = viewPager.getCurrentItem();

        if (id == R.id.sort_option_1) {
            switch (currentTab) {
                case 0: viewPagerAdapter.getTeamsFragment().sortByName(); break;
                case 1: viewPagerAdapter.getPlayersFragment().sortByName(); break;
                case 2: viewPagerAdapter.getMatchesFragment().sortByDate(); break;
            }
            return true;
        } else if (id == R.id.sort_option_2) {
            switch (currentTab) {
                case 0: viewPagerAdapter.getTeamsFragment().sortByCountry(); break;
                case 1: viewPagerAdapter.getPlayersFragment().sortByAge(); break;
                case 2: viewPagerAdapter.getMatchesFragment().sortByLeague(); break;
            }
            return true;
        } else if (id == R.id.sort_option_3) {
            switch (currentTab) {
                case 0: viewPagerAdapter.getTeamsFragment().sortByYear(); break;
                case 1: viewPagerAdapter.getPlayersFragment().sortByNumber(); break;
                case 2: viewPagerAdapter.getMatchesFragment().sortByHomeTeam(); break;
            }
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}