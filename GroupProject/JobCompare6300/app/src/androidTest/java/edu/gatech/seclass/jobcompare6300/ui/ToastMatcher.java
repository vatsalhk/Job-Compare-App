package edu.gatech.seclass.jobcompare6300.ui;

import android.os.IBinder;
import android.view.WindowManager;

import androidx.test.espresso.Root;

import org.hamcrest.Description;
import org.hamcrest.TypeSafeMatcher;
import android.util.Log;

/**
 * Custom Matcher to check if a Toast message is displayed.
 */
public class ToastMatcher extends TypeSafeMatcher<Root> {

    @Override
    public void describeTo(Description description) {
        description.appendText("is toast");
    }

    @Override
    public boolean matchesSafely(Root root) {
        int type = root.getWindowLayoutParams().get().type;
        Log.d("ToastMatcher", "Toast window type: " + type);
        if (type == WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY|| type == WindowManager.LayoutParams.TYPE_TOAST || type == WindowManager.LayoutParams.TYPE_BASE_APPLICATION) {

            IBinder windowToken = root.getDecorView().getWindowToken();
            IBinder appToken = root.getDecorView().getApplicationWindowToken();
            return windowToken == appToken;
        }
        return false;
    }
}



