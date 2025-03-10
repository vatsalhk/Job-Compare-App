package edu.gatech.seclass.jobcompare6300.ui;

import android.view.View;
import android.widget.SeekBar;
import androidx.test.espresso.UiController;
import androidx.test.espresso.ViewAction;
import org.hamcrest.Matcher;
import static androidx.test.espresso.matcher.ViewMatchers.isAssignableFrom;

/**
 * supporting helper function for AdjustSettingActivityTest to simulate and verify SeekBar element in UI
 */

public class SetSeekBarProgressAction implements ViewAction {
    private final int progress;

    public SetSeekBarProgressAction(int progress) {
        this.progress = progress;
    }

    @Override
    public Matcher<View> getConstraints() {
        return isAssignableFrom(SeekBar.class);
    }

    @Override
    public String getDescription() {
        return "Set progress on a SeekBar to " + progress;
    }

    @Override
    public void perform(UiController uiController, View view) {
        SeekBar seekBar = (SeekBar) view;
        seekBar.setProgress(progress);

    }
}
