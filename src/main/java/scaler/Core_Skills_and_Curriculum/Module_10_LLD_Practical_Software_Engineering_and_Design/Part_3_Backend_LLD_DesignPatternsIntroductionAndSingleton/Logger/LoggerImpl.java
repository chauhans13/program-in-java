package scaler.Core_Skills_and_Curriculum.Module_10_LLD_Practical_Software_Engineering_and_Design.Part_3_Backend_LLD_DesignPatternsIntroductionAndSingleton.Logger;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class LoggerImpl implements Logger {

    private static LoggerImpl logger = null;

    private PrintWriter writer;
    private String logFilePaht;

    private final DateTimeFormatter formatter =  DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private LoggerImpl(){}
    public static Logger getInstance(){
        if(logger == null){
            synchronized (LoggerImpl.class){
                if(logger == null)
                    logger = new LoggerImpl();
            }
        }
        return logger;
    }

    public static void resetInstance(){ logger = null;  }
    @Override
    public void log(LogLevel level, String message) {
        if (writer == null) {
            throw new IllegalStateException("Logger is not initialized. Please set the log file using setLogFile().");
        }
        if (writer.checkError()) {
            throw new IllegalStateException("Logger has been closed. Cannot write to the log file.");
        }
        String timestamp = LocalDateTime.now().format(formatter);
        writer.println(timestamp + " [" + level + "] " + message);
        writer.flush();
    }

    @Override
    public void setLogFile(String filePath) {
        if (logFilePaht == null || !logFilePaht.equals(filePath)) {
            logFilePaht = filePath;
            if (writer != null) {
                writer.close();
            }
            try {
                writer = new PrintWriter(new FileWriter(logFilePaht, true));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    @Override
    public String getLogFile() {
        return this.logFilePaht;
    }

    @Override
    public void flush() {
        if(writer !=null)
            writer.flush();
    }

    @Override
    public void close() {
        if(writer!=null) {
            writer.close();
            writer = null;
        }
    }
}