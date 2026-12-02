package com.example.assignmentone;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

/**
 * MainActivity is the entry screen of the CampusLife application.
 *
 * It displays a banner with the application title and a 2x2 grid of four
 * ImageButtons (Facilities, Events, Clubs and Support). When a button is
 * tapped, a Toast confirms the selection and {@link DetailActivity} is opened
 * with the index of the selected topic passed through an explicit Intent.
 */
public class MainActivity extends AppCompatActivity {

    /**
     * Key used to pass the selected topic index to {@link DetailActivity}.
     * The value must stay in sync with the arrays declared in
     * res/values/array.xml: 0 = Facilities, 1 = Events, 2 = Clubs, 3 = Support.
     */
    public static final String EXTRA_TOPIC_INDEX = "extra_topic_index";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    /**
     * Handles a tap on the Facilities image button (index 0).
     *
     * @param view the ImageButton that was tapped
     */
    public void onFacilitiesClick(View view) {
        Toast.makeText(this, "Facilities clicked", Toast.LENGTH_SHORT).show();
        openDetail(0);
    }

    /**
     * Handles a tap on the Events image button (index 1).
     *
     * @param view the ImageButton that was tapped
     */
    public void onEventsClick(View view) {
        Toast.makeText(this, "Events clicked", Toast.LENGTH_SHORT).show();
        openDetail(1);
    }

    /**
     * Handles a tap on the Clubs image button (index 2).
     *
     * @param view the ImageButton that was tapped
     */
    public void onClubsClick(View view) {
        Toast.makeText(this, "Clubs clicked", Toast.LENGTH_SHORT).show();
        openDetail(2);
    }

    /**
     * Handles a tap on the Support image button (index 3).
     *
     * @param view the ImageButton that was tapped
     */
    public void onSupportClick(View view) {
        Toast.makeText(this, "Support clicked", Toast.LENGTH_SHORT).show();
        openDetail(3);
    }

    /**
     * Opens {@link DetailActivity} for the given topic index.
     *
     * An explicit Intent is used because the target activity belongs to the
     * same application package, and the index is attached as an int extra so
     * that DetailActivity can look up the matching data from array.xml.
     *
     * @param index position of the selected topic in the resource arrays
     */
    private void openDetail(int index) {
        Intent intent = new Intent(this, DetailActivity.class);
        intent.putExtra(EXTRA_TOPIC_INDEX, index);
        startActivity(intent);
    }
}

