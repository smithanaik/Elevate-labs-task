package com.ToDoApp;

import javax.swing.*;
import java.awt.*;

public class ToDoApp {

	public static void main(String[] args) {
		JFrame frame = new JFrame("ToDoApp");
		frame.setVisible(true);
		frame.setSize(800, 400);
		frame.setLayout(new BorderLayout());

		JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JTextField tf = new JTextField(20);
		topPanel.add(tf);
		JButton btn1 = new JButton("Add");
		topPanel.add(btn1);

		JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
		JButton btn2 = new JButton("Delete");
		bottomPanel.add(btn2);

		DefaultListModel<String> taskListmodel = new DefaultListModel<>();
		JList<String> taskList = new JList<>(taskListmodel);
		taskList.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		JScrollPane scrollPane = new JScrollPane(taskList);
		scrollPane.setPreferredSize(new Dimension(760, 240));

		frame.add(topPanel, BorderLayout.NORTH);
		frame.add(scrollPane, BorderLayout.CENTER);
		frame.add(bottomPanel, BorderLayout.SOUTH);

		btn1.addActionListener(e -> {
			String task = tf.getText().trim();
			if (!task.isEmpty()) {
				taskListmodel.addElement(task);
				tf.setText("");
			} else {
				JOptionPane.showMessageDialog(frame, "Please enter a task.");
			}
		});

		btn2.addActionListener(e -> {
			int selectedIndex = taskList.getSelectedIndex();
			if (selectedIndex != -1) {
				taskListmodel.remove(selectedIndex);
			} else {
				JOptionPane.showMessageDialog(frame, "Please select a task to delete.");
			}
		});

	}

}
