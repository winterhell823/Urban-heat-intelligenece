package com.isro.urbanheat.util;

import org.locationtech.jts.geom.Geometry;
import org.locationtech.jts.io.geojson.GeoJsonReader;
import org.locationtech.jts.io.geojson.GeoJsonWriter;

/**
 * Helper for converting between JTS Geometry objects (used by Hibernate Spatial / PostGIS)
 * and GeoJSON strings (used by the React/Leaflet frontend).
 */
public final class GeoJsonUtil {

    private GeoJsonUtil() {
    }

    public static String toGeoJson(Geometry geometry) {
        if (geometry == null) {
            return null;
        }
        GeoJsonWriter writer = new GeoJsonWriter();
        writer.setEncodeCRS(false);
        return writer.write(geometry);
    }

    public static Geometry fromGeoJson(String geoJson) {
        if (geoJson == null || geoJson.isBlank()) {
            return null;
        }
        try {
            GeoJsonReader reader = new GeoJsonReader();
            return reader.read(geoJson);
        } catch (Exception e) {
            throw new IllegalArgumentException("Invalid GeoJSON payload", e);
        }
    }
}