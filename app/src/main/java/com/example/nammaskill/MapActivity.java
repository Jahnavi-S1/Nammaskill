package com.example.nammaskill;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapActivity extends AppCompatActivity implements OnMapReadyCallback {

    GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_map);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        // 🚩 India view (IMPORTANT)
        LatLng india = new LatLng(20.5937, 78.9629);

        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(india, 4));

        // 📍 Markers
        mMap.addMarker(new MarkerOptions()
                .position(new LatLng(28.7041, 77.1025))
                .title("Delhi Skill Center"));

        mMap.addMarker(new MarkerOptions()
                .position(new LatLng(12.9716, 77.5946))
                .title("Bangalore IT Center"));

        mMap.addMarker(new MarkerOptions()
                .position(new LatLng(19.0760, 72.8777))
                .title("Mumbai Training Center"));
    }
}