/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.controller;

import com.mycompany.cycletrack.dao.ActivityDAO;
import com.mycompany.cycletrack.dao.CheckpointDAO;
import com.mycompany.cycletrack.model.Activity;
import com.mycompany.cycletrack.model.Checkpoint;
import java.util.List;
/**
 *
 * @author user
 */
public class ActivityController {
    private ActivityDAO activityDAO;
    private CheckpointDAO checkpointDAO;

    public ActivityController() {
        this.activityDAO = new ActivityDAO();
        this.checkpointDAO = new CheckpointDAO();
    }

    public List<Activity> getUserActivities(int userId) {
        return activityDAO.findByUserId(userId);
    }

    public String saveActivityWithCheckpoints(int userId, String title, String description, List<String> checkpointNames, List<String> checkpointAtList) {
        System.out.println("DEBUG: ActivityController.saveActivityWithCheckpoints called");
        
        Activity activity = new Activity();
        activity.setUserId(userId);
        activity.setTitle(title);
        activity.setDescription(description);

        int activityId = activityDAO.save(activity);
        System.out.println("DEBUG: ActivityController activityId from DAO: " + activityId);
        
        if (activityId != -1) {
            for (int i = 0; i < checkpointNames.size(); i++) {
                Checkpoint cp = new Checkpoint();
                cp.setActivityId(activityId);
                cp.setName(checkpointNames.get(i));
                cp.setOrderIndex(i);
                
                String dateTime = (checkpointAtList != null && i < checkpointAtList.size()) ? checkpointAtList.get(i) : null;
                if (dateTime == null || dateTime.isEmpty()) {
                    dateTime = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
                } else if (!dateTime.contains(" ") && dateTime.contains(":")) {
                    // Only time HH:mm provided
                    dateTime = java.time.LocalDate.now().toString() + " " + dateTime + ":00";
                } else if (!dateTime.contains(" ") && dateTime.contains("-")) {
                    // Only date yyyy-MM-dd provided
                    dateTime = dateTime + " " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
                }
                
                cp.setCheckpointAt(dateTime);
                
                if (i == 0) {
                    cp.setType("start");
                } else if (i == checkpointNames.size() - 1) {
                    cp.setType("finish");
                } else {
                    cp.setType("checkpoint");
                }
                
                checkpointDAO.save(cp);
            }
            System.out.println("DEBUG: ActivityController wizard save SUCCESS");
            return "SUCCESS";
        }
        
        System.out.println("DEBUG: ActivityController wizard save FAILED");
        return "Gagal menyimpan activity.";
    }

    public Activity getActivityById(int activityId) {
        return activityDAO.findById(activityId);
    }
}


