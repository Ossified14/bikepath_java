/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.controller;

import com.mycompany.cycletrack.dao.CheckpointDAO;
import com.mycompany.cycletrack.model.Checkpoint;
import java.util.List;
/**
 *
 * @author user
 */


public class CheckpointController {
    private CheckpointDAO checkpointDAO;

    public CheckpointController() {
        this.checkpointDAO = new CheckpointDAO();
    }

    public List<Checkpoint> getActivityCheckpoints(int activityId) {
        return checkpointDAO.findByActivityId(activityId);
    }

    public String addCheckpoint(int activityId, String locationName, String dateTime) {
        if (locationName.isEmpty()) return "Nama lokasi tidak boleh kosong.";
        
        String finalDateTime = dateTime;
        if (finalDateTime == null || finalDateTime.isEmpty()) {
            finalDateTime = java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        } else if (finalDateTime.length() <= 10) {
            if (finalDateTime.contains(":")) {
                finalDateTime = java.time.LocalDate.now().toString() + " " + finalDateTime + ":00";
            } else if (finalDateTime.contains("-")) {
                finalDateTime = finalDateTime + " " + java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm:ss"));
            }
        }

        List<Checkpoint> checkpoints = checkpointDAO.findByActivityId(activityId);
        Checkpoint start = null;
        Checkpoint finish = null;
        for (Checkpoint cp : checkpoints) {
            if (cp.getType().equals("start")) start = cp;
            if (cp.getType().equals("finish")) finish = cp;
        }

        if (start == null || finish == null) return "Data activity tidak valid (Start/Finish tidak ditemukan).";

        if (finalDateTime.compareTo(start.getCheckpointAt()) < 0) {
            return "Waktu checkpoint tidak boleh sebelum waktu Start (" + start.getCheckpointAt() + ")";
        }
        if (finalDateTime.compareTo(finish.getCheckpointAt()) > 0) {
            return "Waktu checkpoint tidak boleh setelah waktu Finish (" + finish.getCheckpointAt() + ")";
        }

        int newCpOrder = finish.getOrderIndex();

        Checkpoint newCp = new Checkpoint();
        newCp.setActivityId(activityId);
        newCp.setName(locationName);
        newCp.setOrderIndex(newCpOrder);
        newCp.setType("checkpoint");
        newCp.setCheckpointAt(finalDateTime);

        if (checkpointDAO.save(newCp)) {
            checkpointDAO.updateOrderIndex(finish.getId(), newCpOrder + 1);
            return "SUCCESS";
        }
        return "Gagal menambah checkpoint.";
    }

    public String updateFinishTime(int activityId, String newDateTime) {
        if (newDateTime == null || newDateTime.isEmpty()) return "Waktu baru tidak boleh kosong.";
        
        List<Checkpoint> checkpoints = checkpointDAO.findByActivityId(activityId);
        Checkpoint finish = null;
        Checkpoint lastIntermediate = null;
        
        for (Checkpoint cp : checkpoints) {
            if (cp.getType().equals("finish")) finish = cp;
            else lastIntermediate = cp; 
        }
        
        if (finish == null) return "Data finish tidak ditemukan.";
        
        if (lastIntermediate != null && newDateTime.compareTo(lastIntermediate.getCheckpointAt()) < 0) {
            return "Waktu Finish baru tidak boleh lebih cepat dari checkpoint terakhir (" + lastIntermediate.getName() + " pada " + lastIntermediate.getCheckpointAt() + ")";
        }
        
        if (checkpointDAO.updateCheckpointTime(finish.getId(), newDateTime)) {
            return "SUCCESS";
        }
        return "Gagal memperbarui waktu Finish.";
    }

    public String deleteCheckpoint(int checkpointId) {
        return "Not implemented directly without type check";
    }

    public String deleteCheckpoint(Checkpoint checkpoint) {
        if (checkpoint.getType().equals("start") || checkpoint.getType().equals("finish")) {
            return "Start dan Finish tidak bisa dihapus.";
        }

        if (checkpointDAO.delete(checkpoint.getId())) {
            reindexCheckpoints(checkpoint.getActivityId());
            return "SUCCESS";
        }
        return "Gagal menghapus checkpoint.";
    }

    private void reindexCheckpoints(int activityId) {
        List<Checkpoint> checkpoints = checkpointDAO.findByActivityId(activityId);
        for (int i = 0; i < checkpoints.size(); i++) {
            checkpointDAO.updateOrderIndex(checkpoints.get(i).getId(), i);
        }
    }
}
