package com.example.tp6.ui;

import android.content.Intent;

import androidx.appcompat.app.AppCompatActivity;

import com.example.tp6.R;
import com.example.tp6.ui.InstrumentListActivity;
import com.example.tp6.ui.LoginActivity;
import com.example.tp6.ui.MesEmpruntsActivity;
import com.example.tp6.ui.PanierActivity;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class NavigationHelper {

    public static void setup(
            AppCompatActivity activity,
            BottomNavigationView nav
    ) {

        nav.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.nav_instruments) {

                activity.startActivity(
                        new Intent(activity,
                                InstrumentListActivity.class));

                return true;
            }

            if (id == R.id.nav_panier) {

                activity.startActivity(
                        new Intent(activity,
                                PanierActivity.class));

                return true;
            }

            if (id == R.id.nav_emprunts) {

                activity.startActivity(
                        new Intent(activity,
                                MesEmpruntsActivity.class));

                return true;
            }

            if (id == R.id.nav_logout) {

                activity.startActivity(
                        new Intent(activity,
                                LoginActivity.class));

                activity.finishAffinity();

                return true;
            }

            return false;
        });
    }
}