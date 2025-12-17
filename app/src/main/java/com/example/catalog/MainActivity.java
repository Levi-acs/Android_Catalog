package com.example.catalog;

import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.SearchView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ShareActionProvider;
import androidx.core.view.MenuItemCompat;
import androidx.appcompat.widget.ShareActionProvider;


import java.util.Arrays;
import java.util.List;

public class MainActivity extends AppCompatActivity
        implements SearchView.OnQueryTextListener {

    private List<String> products =
            Arrays.asList("android", "ios", "mobile", "java", "agile");

    private ShareActionProvider shareActionProvider;

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.main, menu);

        MenuItem shareItem = menu.findItem(R.id.action_share);

        shareActionProvider =
                (ShareActionProvider) MenuItemCompat.getActionProvider(shareItem);

        if (shareActionProvider != null) {
            shareActionProvider.setShareIntent(getShareIntent());
        }

        return true;
    }


    // ✅ Método corrigido
    private Intent getShareIntent() {
        Intent intent = new Intent(Intent.ACTION_SEND);
        intent.setType("text/plain");
        intent.putExtra(Intent.EXTRA_TEXT, getInformation());
        return intent;
    }

    private String getInformation() {
        return "information for sharing";
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if(id == R.id.action_filter_android){
            item.setChecked(true);
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    @Override
    public boolean onQueryTextChange(String novoTexto) {
        return false;
    }

    @Override
    public boolean onQueryTextSubmit(String text) {
        text = text.toLowerCase();

        TextView view = getSupportFragmentManager()
                .findFragmentById(R.id.container)
                .getView()
                .findViewById(R.id.search_result);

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
