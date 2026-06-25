package com.spectrans.model;



public class LoadingPoint {

    private Long id;

    private Location location;

    private double actualLoadingVolume;
    private int actualTankCount;

    private boolean completed;
    private boolean hasSection;

    private String beforePhotoUri;
    private String afterPhotoUri;

    public Location getLocation() {
        return location;
    }

    public double getActualLoadingVolume() {
        return actualLoadingVolume;
    }

    public int getActualTankCount() {
        return actualTankCount;
    }

    public Long getId() {
        return id;
    }

    public void setActualLoadingVolume(double actualLoadingVolume) {
        this.actualLoadingVolume = actualLoadingVolume;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public void setBeforePhotoUri(String beforePhotoUri) {
        this.beforePhotoUri = beforePhotoUri;
    }

    public void setAfterPhotoUri(String afterPhotoUri) {
        this.afterPhotoUri = afterPhotoUri;
    }

    public void setActualTankCount(int actualTankCount) {
        this.actualTankCount = actualTankCount;
    }

    public void setSection(boolean section) {
        hasSection = section;
    }

    public boolean isCompleted() {
        return completed;
    }


    public void setLocation(Location location) {
        this.location = location;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
