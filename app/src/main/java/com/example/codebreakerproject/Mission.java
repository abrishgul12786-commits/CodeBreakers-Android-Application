
package com.example.codebreakerproject;

public class Mission {

    private int missionNumber;
    private String missionName;
    private String missionDescription;
    private int xp;
    private boolean unlocked;
    private boolean completed;

    public Mission(int missionNumber, String missionName,
                   String missionDescription, int xp,
                   boolean unlocked, boolean completed) {

        this.missionNumber = missionNumber;
        this.missionName = missionName;
        this.missionDescription = missionDescription;
        this.xp = xp;
        this.unlocked = unlocked;
        this.completed = completed;
    }

    public int getMissionNumber() {
        return missionNumber;
    }

    public String getMissionName() {
        return missionName;
    }

    public String getMissionDescription() {
        return missionDescription;
    }

    public int getXp() {
        return xp;
    }

    public boolean isUnlocked() {
        return unlocked;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setUnlocked(boolean unlocked) {
        this.unlocked = unlocked;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
}
