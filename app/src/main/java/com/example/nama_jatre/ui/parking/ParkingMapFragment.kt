package com.example.nama_jatre.ui.parking

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import com.example.nama_jatre.BuildConfig
import com.example.nama_jatre.R
import com.example.nama_jatre.data.model.ParkingZone
import com.example.nama_jatre.databinding.FragmentParkingMapBinding
import com.example.nama_jatre.viewmodel.MainViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.BitmapDescriptorFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.material.snackbar.Snackbar

class ParkingMapFragment : Fragment(), OnMapReadyCallback {

    private var _binding: FragmentParkingMapBinding? = null
    private val binding get() = _binding!!
    private val viewModel: MainViewModel by activityViewModels()
    private var map: GoogleMap? = null
    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { permissions ->
        val granted = permissions[Manifest.permission.ACCESS_FINE_LOCATION] == true ||
            permissions[Manifest.permission.ACCESS_COARSE_LOCATION] == true
        if (granted) {
            enableMyLocation()
        } else if (isAdded) {
            Snackbar.make(binding.root, getString(R.string.location_permission_denied), Snackbar.LENGTH_LONG).show()
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentParkingMapBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        if (BuildConfig.HAS_MAPS_API_KEY) {
            val mapFragment = childFragmentManager.findFragmentById(R.id.mapContainer) as? SupportMapFragment
                ?: SupportMapFragment.newInstance().also {
                    childFragmentManager.beginTransaction()
                        .replace(R.id.mapContainer, it)
                        .commitNow()
                }
            mapFragment.getMapAsync(this)
            binding.demoMapPanel.visibility = View.GONE
        } else {
            binding.demoMapPanel.visibility = View.VISIBLE
        }

        viewModel.parkingZones.observe(viewLifecycleOwner) { zones ->
            if (!isAdded) return@observe
            binding.tvDemoMapPoints.text = zones.joinToString(separator = "\n") { "${it.name} - ${it.type}" }
            map?.let { googleMap ->
                renderMarkers(googleMap, zones)
            }
        }
        viewModel.error.observe(viewLifecycleOwner) { message ->
            if (isAdded) Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
        }

        if (viewModel.parkingZones.value == null) {
            viewModel.fetchParkingZones()
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap
        val jatreLocation = LatLng(15.3647, 75.1240)
        googleMap.moveCamera(CameraUpdateFactory.newLatLngZoom(jatreLocation, 12f))
        requestLocationPermissions()
        
        viewModel.parkingZones.value?.let { zones ->
            renderMarkers(googleMap, zones)
        }
    }

    private fun renderMarkers(googleMap: GoogleMap, zones: List<ParkingZone>) {
        googleMap.clear()
        zones.forEach { zone ->
            val position = LatLng(zone.latitude, zone.longitude)
            val hue = when (zone.type) {
                "FirstAid" -> BitmapDescriptorFactory.HUE_GREEN
                "Emergency" -> BitmapDescriptorFactory.HUE_RED
                "Stall" -> BitmapDescriptorFactory.HUE_AZURE
                "Stage" -> BitmapDescriptorFactory.HUE_VIOLET
                else -> BitmapDescriptorFactory.HUE_ORANGE
            }
            googleMap.addMarker(
                MarkerOptions()
                    .position(position)
                    .title(zone.name)
                    .snippet("Type: ${zone.type}")
                    .icon(BitmapDescriptorFactory.defaultMarker(hue))
            )
        }
        // Center camera around the Jatre center if markers exist
        if (zones.isNotEmpty()) {
            val centerLat = zones.map { it.latitude }.average()
            val centerLng = zones.map { it.longitude }.average()
            googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(LatLng(centerLat, centerLng), 16f))
        }
    }

    private fun requestLocationPermissions() {
        if (hasLocationPermission()) {
            enableMyLocation()
        } else {
            locationPermissionLauncher.launch(
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                )
            )
        }
    }

    private fun enableMyLocation() {
        val googleMap = map ?: return
        if (!hasLocationPermission()) return
        runCatching { googleMap.isMyLocationEnabled = true }
    }

    private fun hasLocationPermission(): Boolean {
        val context = context ?: return false
        return ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED ||
            ContextCompat.checkSelfPermission(context, Manifest.permission.ACCESS_COARSE_LOCATION) == PackageManager.PERMISSION_GRANTED
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    companion object {
        private const val TAG = "ParkingMapFragment"
    }
}
