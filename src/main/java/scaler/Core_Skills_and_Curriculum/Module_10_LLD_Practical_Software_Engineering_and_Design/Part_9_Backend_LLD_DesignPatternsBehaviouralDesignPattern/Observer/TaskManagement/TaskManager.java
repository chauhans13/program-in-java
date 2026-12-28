package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_9_Backend_LLD_DesignPatternsBehaviouralDesignPattern.Observer.TaskManagement;

public class TaskManager extends Publisher{

   /* private EmailService emailService = new EmailService();
    private SlackService slackService = new SlackService();
    private AppService appService = new AppService();*/


    public void assignTask(Long taskId, Long userId) {
        notifyObservers(taskId,userId);
        /*emailService.sendEmail(userId, taskId);
        slackService.sendSlack(userId, taskId);
        appService.sendPush(userId, taskId);*/

    }
}