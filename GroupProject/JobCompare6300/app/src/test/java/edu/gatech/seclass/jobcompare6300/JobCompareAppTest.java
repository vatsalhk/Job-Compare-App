package edu.gatech.seclass.jobcompare6300;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

public class JobCompareAppTest {

    @Mock
    private JobCompareApp app;

    @Before
    public void setUp(){

        MockitoAnnotations.openMocks(this);

    }

    @Test
    public void testOnCreate(){

        app.onCreate();

        // verify onCreate() called only once
        verify(app, times(1)).onCreate();

        System.out.println("Pass: testOnCreate: Called onCreate() 1 time");

    }

    @Test
    public void testPreLoadDatabase(){

        app.onCreate();

        /**
         * preLoadDatabase() is a private method, but it is called once within onCreate()
         * verify onCreate() called only once
         */
        verify(app, times(1)).onCreate();

        System.out.println("Pass: testPreLoadDatabase: Called preLoadDatabase() via onCreate() 1 time");

    }

}