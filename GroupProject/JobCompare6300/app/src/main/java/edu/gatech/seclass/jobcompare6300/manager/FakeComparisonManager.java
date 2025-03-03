package edu.gatech.seclass.jobcompare6300.manager;

import android.content.Context;

public class FakeComparisonManager extends ComparisonManager {

    private boolean compareAvailable = false;

    public FakeComparisonManager(Context context) {
        super(context);
    }

    public void setCompareAvailable(boolean available) {
        this.compareAvailable = available;
    }

    @Override
    public void isCompareAvailable(DataCallback<Boolean> callback) {
        callback.onDataLoaded(compareAvailable);
    }
}

