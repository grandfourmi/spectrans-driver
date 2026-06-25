package com.spectrans.model;

import java.util.Collections;
import java.util.List;

public class Route {

    private final List<LoadingPoint> loadingPoints;

    public Route(List<LoadingPoint> loadingPoints) {
        this.loadingPoints = loadingPoints;
    }

    public List<LoadingPoint> getLoadingPoints() {
        return Collections.unmodifiableList(loadingPoints);
    }

}