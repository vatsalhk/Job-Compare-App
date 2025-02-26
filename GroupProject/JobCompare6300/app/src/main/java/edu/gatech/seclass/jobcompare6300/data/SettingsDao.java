package edu.gatech.seclass.jobcompare6300.data;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import edu.gatech.seclass.jobcompare6300.model.ComparisonSettings;

/**
 * SettingsDao provides data access operations for 'settings' table.
 */
@Dao
public interface SettingsDao {

    @Insert
    long insertSettings(ComparisonSettings settings);

    @Update
    int updateSettings(ComparisonSettings settings);


    @Query("SELECT * FROM settings WHERE remarkName = 'Default Settings' LIMIT 1")
    ComparisonSettings getDefaultSettings();


    @Query("SELECT * FROM settings LIMIT 1")
    ComparisonSettings getSingleSettings();

    @Query("SELECT * FROM settings")
    List<ComparisonSettings> getAllSettings();
}
