package com.example.map;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import android.Manifest;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;

public class MainActivity extends FragmentActivity
        implements OnMapReadyCallback {

    private GoogleMap mMap;

    // Marker unique qui bouge
    private Marker currentMarker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        // Service de localisation
        LocationManager locationManager =
                (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        // Position initiale
        LatLng sydney = new LatLng(-34, 151);

        mMap.addMarker(
                new MarkerOptions()
                        .position(sydney)
                        .title("Marker in Sydney")
        );

        Toast.makeText(
                getApplicationContext(),
                "Map Ready",
                Toast.LENGTH_SHORT
        ).show();

        // Vérifier permission GPS
        boolean permissionGranted =

                ActivityCompat.checkSelfPermission(
                        this,
                        Manifest.permission.ACCESS_FINE_LOCATION
                ) == PackageManager.PERMISSION_GRANTED;

        if (permissionGranted) {

            // Écouter les changements de position
            locationManager.requestLocationUpdates(

                    LocationManager.GPS_PROVIDER,

                    1000,

                    50,

                    new LocationListener() {

                        @Override
                        public void onLocationChanged(Location location) {

                            double latitude =
                                    location.getLatitude();

                            double longitude =
                                    location.getLongitude();

                            Toast.makeText(
                                    getApplicationContext(),
                                    latitude + " " + longitude,
                                    Toast.LENGTH_SHORT
                            ).show();

                            // Nouvelle position
                            LatLng pos =
                                    new LatLng(latitude, longitude);

                            // Si le marker n'existe pas
                            if (currentMarker == null) {

                                currentMarker =
                                        mMap.addMarker(

                                                new MarkerOptions()
                                                        .position(pos)
                                                        .title("Position actuelle")
                                        );

                            } else {

                                // Déplacer le marker existant
                                currentMarker.setPosition(pos);
                            }

                            // Animation caméra
                            mMap.animateCamera(
                                    CameraUpdateFactory
                                            .newLatLngZoom(pos, 15f)
                            );
                        }

                        @Override
                        public void onStatusChanged(String provider,
                                                    int status,
                                                    Bundle extras) {

                        }

                        @Override
                        public void onProviderEnabled(String provider) {

                        }

                        @Override
                        public void onProviderDisabled(String provider) {

                            buildAlertMessageNoGps();
                        }
                    }
            );

        } else {

            // Demander permission runtime
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION
                    },
                    200
            );
        }

        // Caméra initiale
        mMap.moveCamera(
                CameraUpdateFactory.newLatLngZoom(sydney, 5)
        );
    }

    // GPS désactivé
    private void buildAlertMessageNoGps() {

        final AlertDialog.Builder builder =
                new AlertDialog.Builder(this);

        builder.setMessage(
                        "Your GPS seems to be disabled, do you want to enable it?")
                .setCancelable(false)

                .setPositiveButton("Yes",
                        new DialogInterface.OnClickListener() {

                            public void onClick(
                                    final DialogInterface dialog,
                                    final int id) {

                                startActivity(
                                        new Intent(
                                                android.provider.Settings.ACTION_LOCATION_SOURCE_SETTINGS
                                        )
                                );
                            }
                        })

                .setNegativeButton("No",
                        new DialogInterface.OnClickListener() {

                            public void onClick(
                                    final DialogInterface dialog,
                                    final int id) {

                                dialog.cancel();
                            }
                        });

        final AlertDialog alert = builder.create();

        alert.show();
    }

    // Réponse permission runtime
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           String[] permissions,
                                           int[] grantResults) {

        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == 200) {

            if (grantResults.length > 0
                    && grantResults[0]
                    == PackageManager.PERMISSION_GRANTED) {

                Toast.makeText(
                        this,
                        "Permission accordée",
                        Toast.LENGTH_SHORT
                ).show();

                // Relancer la map
                onMapReady(mMap);

            } else {

                Toast.makeText(
                        this,
                        "Permission refusée",
                        Toast.LENGTH_LONG
                ).show();
            }
        }
    }
}