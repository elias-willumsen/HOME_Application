package no.ntnu.idatx1005.demo.utils.elements;

import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import no.ntnu.idatx1005.demo.data.Task;

import java.text.SimpleDateFormat;
import java.util.List;

public class TaskElement extends VBox {
    private final Label personNameLabel;
    private final ProgressBar progressBar;
    private final List<Task> tasks;
    private final TitledPane titledPane;

    public TaskElement(String personName, List<Task> tasks) {
        this.tasks = tasks;

        personNameLabel = new Label(personName);
        progressBar = new ProgressBar(0);

        updateProgressBar();

        HBox header = new HBox(10, personNameLabel, progressBar);
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        header.getChildren().add(spacer);

        VBox taskList = new VBox(10);
        for (Task task : tasks) {
            HBox taskItem = new HBox(10);
            Label taskNameLabel = new Label(task.getTaskName());
            Label taskDescriptionLabel = new Label(task.getTaskDescription());
            Label dueDateLabel = new Label(new SimpleDateFormat("dd-MM HH:mm").format(task.getDueDate()));
            CheckBox doneCheckBox = new CheckBox("");
            doneCheckBox.setSelected(task.getTaskStatus());
            doneCheckBox.setOnAction(event -> {
                task.setTaskStatus(doneCheckBox.isSelected());
                updateProgressBar();
            });

            taskItem.getChildren().addAll(taskNameLabel, taskDescriptionLabel, dueDateLabel, doneCheckBox);
            taskList.getChildren().add(taskItem);
        }

        titledPane = new TitledPane("", taskList);
        titledPane.setGraphic(header);
        titledPane.setExpanded(false);

        getChildren().add(titledPane);
        setSpacing(10);
    }

    private void updateProgressBar() {
        long completedTasks = tasks.stream().filter(Task::getTaskStatus).count();
        progressBar.setProgress((double) completedTasks / tasks.size());
    }
}