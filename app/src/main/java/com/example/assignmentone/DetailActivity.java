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

        // 1. Which topic was selected? Default to the first one if nothing arrived.
        int index = getIntent().getIntExtra(MainActivity.EXTRA_TOPIC_INDEX, 0);

        // 2. Read the four arrays declared in res/values/array.xml
        String[] images   = getResources().getStringArray(R.array.string_array_images);
        String[] headers  = getResources().getStringArray(R.array.string_array_headers);
        String[] titles   = getResources().getStringArray(R.array.string_array_titles);
        String[] contents = getResources().getStringArray(R.array.string_array_content);

        // 3. Keep the index inside the valid range so a bad value can never crash.
        //    Math.max / Math.min are used instead of an if statement.
        index = Math.max(0, Math.min(index, titles.length - 1));

        // 4. Look up the views in activity_detail.xml
        ImageView icon        = findViewById(R.id.detail_icon);
        TextView headerTitle  = findViewById(R.id.detail_header_title);
        TextView title        = findViewById(R.id.detail_title);
        TextView content      = findViewById(R.id.detail_content);

        // 5. Convert the drawable name ("img_btn_facilities") into a real resource id
        String imageName = images[index].trim();
        int imageResId = getResources().getIdentifier(imageName, "drawable", getPackageName());
        icon.setImageResource(imageResId);

        // 6. Fill every view with the data for the selected topic
        headerTitle.setText(headers[index].trim());
        title.setText(titles[index].trim());
        content.setText(contents[index].replace("\\n", "\n").trim());
    }
}
