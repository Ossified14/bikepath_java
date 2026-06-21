/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.cycletrack.view.panels;

import com.mycompany.cycletrack.db.SessionManager;
import com.mycompany.cycletrack.controller.ActivityController;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author user
 */

public class ActivityWizardDialog extends JDialog {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private ActivityController activityController;
    
    // Data Tahap 1
    private JTextField txtTitle, txtStart, txtFinish;
    private JTextField txtStartDate, txtStartTime, txtFinishDate, txtFinishTime;
    private JTextArea txtDesc;
    
    // Data Tahap 2
    private List<String> intermediateCheckpoints;
    private List<String> intermediateDateTimes;
    private DefaultListModel<String> timelineModel;
    private JList<String> timelineList;
    private JTextField txtNewCheckpoint, txtNewDate, txtNewTime;

    public ActivityWizardDialog(Frame owner) {
        super(owner, "Wizard Activity Baru", true);
        this.activityController = new ActivityController();
        this.intermediateCheckpoints = new ArrayList<>();
        this.intermediateDateTimes = new ArrayList<>();
        
        setSize(650, 700);
        setLocationRelativeTo(owner);
        
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        
        initStage1();
        initStage2();
        
        add(cardPanel);
    }

    private void initStage1() {
        JPanel pnlStage1 = new JPanel(new BorderLayout());
        pnlStage1.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        JPanel pnlFields = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        pnlFields.add(new JLabel("Judul Activity: *"), gbc);
        gbc.gridx = 1;
        txtTitle = new JTextField(20);
        pnlFields.add(txtTitle, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        pnlFields.add(new JLabel("Deskripsi:"), gbc);
        gbc.gridx = 1;
        txtDesc = new JTextArea(3, 20);
        pnlFields.add(new JScrollPane(txtDesc), gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        pnlFields.add(new JLabel("Lokasi Start: *"), gbc);
        gbc.gridx = 1;
        txtStart = new JTextField(20);
        pnlFields.add(txtStart, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3;
        pnlFields.add(new JLabel("Tanggal Start (yyyy-MM-dd): "), gbc);
        gbc.gridx = 1;
        txtStartDate = new JTextField(10);
        txtStartDate.setText(java.time.LocalDate.now().toString());
        pnlFields.add(txtStartDate, gbc);
        
        gbc.gridx = 0; gbc.gridy = 4;
        pnlFields.add(new JLabel("Waktu Start (HH:mm): "), gbc);
        gbc.gridx = 1;
        txtStartTime = new JTextField(10);
        txtStartTime.setText(java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")));
        pnlFields.add(txtStartTime, gbc);
        
        gbc.gridx = 0; gbc.gridy = 5;
        pnlFields.add(new JLabel("Lokasi Finish: *"), gbc);
        gbc.gridx = 1;
        txtFinish = new JTextField(20);
        pnlFields.add(txtFinish, gbc);
        
        gbc.gridx = 0; gbc.gridy = 6;
        pnlFields.add(new JLabel("Tanggal Finish (yyyy-MM-dd): "), gbc);
        gbc.gridx = 1;
        txtFinishDate = new JTextField(10);
        txtFinishDate.setText(java.time.LocalDate.now().toString());
        pnlFields.add(txtFinishDate, gbc);
        
        gbc.gridx = 0; gbc.gridy = 7;
        pnlFields.add(new JLabel("Waktu Finish (HH:mm): "), gbc);
        gbc.gridx = 1;
        txtFinishTime = new JTextField(10);
        txtFinishTime.setText(java.time.LocalTime.now().plusHours(1).format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")));
        pnlFields.add(txtFinishTime, gbc);
        
        pnlStage1.add(new JLabel("Tahap 1: Informasi Dasar", JLabel.CENTER), BorderLayout.NORTH);
        pnlStage1.add(pnlFields, BorderLayout.CENTER);
        
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnNext = new JButton("Lanjut");
        JButton btnCancel = new JButton("Batal");
        
        btnNext.addActionListener(e -> {
            if (txtTitle.getText().isEmpty() || txtStart.getText().isEmpty() || txtFinish.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Judul, Start, dan Finish wajib diisi!");
            } else {
                String startDateTime = txtStartDate.getText() + " " + txtStartTime.getText() + ":00";
                String finishDateTime = txtFinishDate.getText() + " " + txtFinishTime.getText() + ":00";
                
                if (finishDateTime.compareTo(startDateTime) < 0) {
                    JOptionPane.showMessageDialog(this, "Waktu Finish tidak boleh sebelum waktu Start!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                updateTimelinePreview();
                cardLayout.show(cardPanel, "stage2");
            }
        });
        
        btnCancel.addActionListener(e -> dispose());
        
        pnlButtons.add(btnCancel);
        pnlButtons.add(btnNext);
        pnlStage1.add(pnlButtons, BorderLayout.SOUTH);
        
        cardPanel.add(pnlStage1, "stage1");
    }

    private void initStage2() {
        JPanel pnlStage2 = new JPanel(new BorderLayout());
        pnlStage2.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Timeline Preview
        timelineModel = new DefaultListModel<>();
        timelineList = new JList<>(timelineModel);
        timelineList.setEnabled(false);
        
        JPanel pnlTimeline = new JPanel(new BorderLayout());
        pnlTimeline.add(new JLabel("Preview Timeline:"), BorderLayout.NORTH);
        pnlTimeline.add(new JScrollPane(timelineList), BorderLayout.CENTER);
        
        // Add Checkpoint Form
        JPanel pnlAdd = new JPanel(new GridBagLayout());
        pnlAdd.setBorder(BorderFactory.createTitledBorder("Tambah Checkpoint"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        
        gbc.gridx = 0; gbc.gridy = 0;
        pnlAdd.add(new JLabel("Nama: "), gbc);
        gbc.gridx = 1;
        txtNewCheckpoint = new JTextField(15);
        pnlAdd.add(txtNewCheckpoint, gbc);
        
        gbc.gridx = 0; gbc.gridy = 1;
        pnlAdd.add(new JLabel("Tanggal: "), gbc);
        gbc.gridx = 1;
        txtNewDate = new JTextField(10);
        txtNewDate.setText(java.time.LocalDate.now().toString());
        pnlAdd.add(txtNewDate, gbc);
        
        gbc.gridx = 0; gbc.gridy = 2;
        pnlAdd.add(new JLabel("Waktu: "), gbc);
        gbc.gridx = 1;
        txtNewTime = new JTextField(10);
        txtNewTime.setText(java.time.LocalTime.now().format(java.time.format.DateTimeFormatter.ofPattern("HH:mm")));
        pnlAdd.add(txtNewTime, gbc);
        
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        JButton btnAdd = new JButton("Tambah ke Timeline");
        pnlAdd.add(btnAdd, gbc);
        
        btnAdd.addActionListener(e -> {
            String name = txtNewCheckpoint.getText().trim();
            String date = txtNewDate.getText().trim();
            String time = txtNewTime.getText().trim();
            
            if (name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Nama checkpoint wajib diisi!");
                return;
            }
            
            String cpDateTime = date + " " + time + ":00";
            String startDateTime = txtStartDate.getText() + " " + txtStartTime.getText() + ":00";
            String finishDateTime = txtFinishDate.getText() + " " + txtFinishTime.getText() + ":00";
            
            if (cpDateTime.compareTo(startDateTime) < 0) {
                JOptionPane.showMessageDialog(this, "Waktu checkpoint tidak boleh sebelum waktu Start!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (cpDateTime.compareTo(finishDateTime) > 0) {
                JOptionPane.showMessageDialog(this, "Waktu checkpoint tidak boleh melebihi waktu Finish!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!intermediateDateTimes.isEmpty()) {
                String prevCP = intermediateDateTimes.get(intermediateDateTimes.size() - 1);
                if (cpDateTime.compareTo(prevCP) < 0) {
                    JOptionPane.showMessageDialog(this, "Waktu checkpoint tidak boleh lebih cepat dari checkpoint sebelumnya!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }

            intermediateCheckpoints.add(name);
            intermediateDateTimes.add(cpDateTime);
            txtNewCheckpoint.setText("");
            updateTimelinePreview();
        });
        
        pnlStage2.add(new JLabel("Tahap 2: Tambah Checkpoint (Opsional)", JLabel.CENTER), BorderLayout.NORTH);
        pnlStage2.add(pnlTimeline, BorderLayout.CENTER);
        
        JPanel pnlButtons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton btnBack = new JButton("Kembali");
        JButton btnFinish = new JButton("Selesai");
        
        btnBack.addActionListener(e -> cardLayout.show(cardPanel, "stage1"));
        
        btnFinish.addActionListener(e -> {
            saveAll();
        });
        
        pnlButtons.add(btnBack);
        pnlButtons.add(btnFinish);
        
        JPanel pnlContainer = new JPanel(new BorderLayout());
        pnlContainer.add(pnlTimeline, BorderLayout.CENTER);
        
        JPanel pnlSouth = new JPanel(new BorderLayout());
        pnlSouth.add(pnlAdd, BorderLayout.CENTER);
        pnlSouth.add(pnlButtons, BorderLayout.SOUTH);
        
        pnlStage2.add(pnlContainer, BorderLayout.CENTER);
        pnlStage2.add(pnlSouth, BorderLayout.SOUTH);
        
        cardPanel.add(pnlStage2, "stage2");
    }

    private void updateTimelinePreview() {
        timelineModel.clear();
        timelineModel.addElement("START: " + txtStart.getText() + " [" + txtStartDate.getText() + " " + txtStartTime.getText() + "]");
        for (int i = 0; i < intermediateCheckpoints.size(); i++) {
            timelineModel.addElement(" -> CP: " + intermediateCheckpoints.get(i) + " [" + intermediateDateTimes.get(i) + "]");
        }
        timelineModel.addElement("FINISH: " + txtFinish.getText() + " [" + txtFinishDate.getText() + " " + txtFinishTime.getText() + "]");
    }

    private void saveAll() {
        List<String> allNames = new ArrayList<>();
        List<String> allDateTimes = new ArrayList<>();
        
        String startDateTime = txtStartDate.getText() + " " + txtStartTime.getText() + ":00";
        String finishDateTime = txtFinishDate.getText() + " " + txtFinishTime.getText() + ":00";
        
        allNames.add(txtStart.getText());
        allDateTimes.add(startDateTime);
        
        if (finishDateTime.compareTo(startDateTime) < 0) {
            JOptionPane.showMessageDialog(this, "Waktu Finish tidak boleh sebelum waktu Start!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
            return;
        }

        for (int i = 0; i < intermediateCheckpoints.size(); i++) {
            String cpDateTime = intermediateDateTimes.get(i);
            if (cpDateTime.compareTo(startDateTime) < 0) {
                JOptionPane.showMessageDialog(this, "Checkpoint '" + intermediateCheckpoints.get(i) + "' tidak boleh sebelum waktu Start!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (cpDateTime.compareTo(finishDateTime) > 0) {
                JOptionPane.showMessageDialog(this, "Checkpoint '" + intermediateCheckpoints.get(i) + "' tidak boleh melebihi waktu Finish!", "Kesalahan Validasi", JOptionPane.ERROR_MESSAGE);
                return;
            }
            allNames.add(intermediateCheckpoints.get(i));
            allDateTimes.add(cpDateTime);
        }
        
        allNames.add(txtFinish.getText());
        allDateTimes.add(finishDateTime);
        
        int userId = SessionManager.getInstance().getCurrentUser().getId();
        String result = activityController.saveActivityWithCheckpoints(
            userId, 
            txtTitle.getText(), 
            txtDesc.getText(), 
            allNames,
            allDateTimes
        );
        
        if (result.equals("SUCCESS")) {
            JOptionPane.showMessageDialog(this, "Activity berhasil disimpan!");
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, result, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

