package com.example.assignmentone;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/**
 * DetailActivity displays the information for the topic the user selected
 * on the main screen. The selected index arrives through the Intent sent by
 * MainActivity, and every piece of data (image name, header, title, body text)
 * is read from the string arrays defined in res/values/array.xml.
 */
public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        // 1. Read which topic the user tapped on the main screen.
        //    If the extra is missing, fall back to the first topic.
        int index = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC_INDEX, 0);

        // 2. Load the four string arrays that hold all topic data.
        String[] images   = getResources().getStringArray(R.array.string_array_images);
        String[] headers  = getResources().getStringArray(R.array.string_array_headers);
        String[] titles   = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);

        // 3. Clamp the index to a valid position so an unexpected value
        //    can never crash the activity (no if statement needed).
        index = Math.max(0, Math.min(index, titles.length - 1));

        // 4. Bind the views defined in activity_detail.xml.
        ImageView icon        = findViewById(R.id.detail_icon);
        TextView headerTitle  = findViewById(R.id.detail_header_title);
        TextView title        = findViewById(R.id.detail_title);
        TextView content      = findViewById(R.id.detail_content);

        // 5. Convert the stored drawable name (e.g. "img_btn_facilities")
        //    into a real resource id at runtime.
        String imageName = images[index].trim();
        int imageResId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        icon.setImageResource(imageResId);

        // 6. Fill the views with the data of the selected topic.
        //    The stored text uses "\n" escapes for line breaks, so they are
        //    converted to real newlines before being displayed.
        headerTitle.setText(headers[index].trim());
        title.setText(titles[index].trim());
        content.setText(contents[index].replace("\\n", "\n").trim());
    }
}
