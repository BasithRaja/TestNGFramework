package ConstantsData;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ConstantData {
	
	public static final String PROP_FILE_PATH="src/main/java/Global.properties";
	public static final String EXCEL_PATH="C:/Users/Administrator/eclipse-workspace/TestNGFramework/src/main/java/ConstantsData/TestNG TestData Sheet/TestNG Test Data sheet.xlsx";
    public static final String FAILED_SCREENSHOT_PATH="target/FailedScreenshots/" + LocalDateTime.now()
                                                .format(DateTimeFormatter.ofPattern("YYYYMMDD_HHMMSS")) + "_test.png";
    public static final String DATE1 ="22/06/2026";
    public static final String COMMENT1 = "Need to visit Mr. Rajasekaran ENT";
    
    
    public static final String DATE2 ="26/06/2026";
    public static final String COMMENT2 = "Need to visit Mrs. Shifana MBBS";
   
}
