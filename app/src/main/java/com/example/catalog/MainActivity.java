package com.example.catalog;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.ShareActionProvider;
import androidx.constraintlayout.widget.Placeholder;
import androidx.core.view.MenuItemCompat;
import androidx.fragment.app.Fragment;

import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements SearchView.OnQueryTextListener {

    private ShareActionProvider shareActionProvider;

    private List<String> products =
            Arrays.asList("android", "ios", "mobile", "java", "agile");

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 🔹 Adiciona o Fragment no container (igual ao código antigo)
        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .add(R.id.container, new SimpleFragment())
                    .commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);

        // 🔹 SEARCH
        MenuItem searchItem = menu.findItem(R.id.action_search);
        SearchView searchView =
                (SearchView) MenuItemCompat.getActionView(searchItem);
        searchView.setOnQueryTextListener(this);

        // 🔹 SHARE
        MenuItem shareItem = menu.findItem(R.id.action_share);
        shareActionProvider =
                (ShareActionProvider) MenuItemCompat.getActionProvider(shareItem);

        if (shareActionProvider != null) {
            shareActionProvider.setShareIntent(getShareIntent());
        }

        return true;
    }

    private Intent getShareIntent() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, getInformation());
        return intent;
    }

    private String getInformation() {
        return "Information for sharing";
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();

        if (id == R.id.action_chekout) {
            Toast.makeText(this,
                    getString(R.string.action_checkout),
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (id == R.id.action_filter_android) {
            item.setChecked(true);
            return true;
        }

        if (id == R.id.action_filter_mobile) {
            item.setChecked(true);
            return true;
        }

        if (id == R.id.action_filter_java) {
            item.setChecked(true);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // 🔹 SEARCH LISTENER
    @Override
    public boolean onQueryTextChange(String newText) {
        return false;
    }

    @Override
    public boolean onQueryTextSubmit(String text) {
        text = text.toLowerCase();

        Fragment fragment =
                getSupportFragmentManager().findFragmentById(R.id.container);

        if (fragment == null || fragment.getView() == null) {
            return false;
        }

        TextView view =
                fragment.getView().findViewById(R.id.search_result);

        for (String name : products) {
            if (name.contains(text)) {
                String result =
                        getString(R.string.results_found, text);
                view.setText(result);
                return true;
            }
        }

        String result =
                getString(R.string.results_not_found, text);
        view.setText(result);

        return true;
    }
}
