package com.orange.automation.utilities;
import java.util.Map.Entry;
import java.io.FileInputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/** Reads key-value configuration from a Java properties file. */
public class ConfigReader {

    private static Logger logger = LogManager.getLogger(ConfigReader.class);

    /**
     * Loads a Java properties file into a map, trimming each key and value.
     *
     * @param filepath path to the properties file to read
     * @return map of trimmed property names and values; an empty map if reading fails
     */
    public Map<String,String> readProperties(String filepath){
        Properties prop=new Properties();
        Map<String,String> map=new HashMap<>();
        try{
            FileInputStream inputStream=new FileInputStream(filepath);
            prop.load(inputStream);
            for(Entry<Object,Object> entry:prop.entrySet()){
                map.put(entry.getKey().toString().trim(), entry.getValue().toString().trim());
            }
            logger.info("Properties file read successfully from: " + filepath);
        }catch(Exception e){
            logger.error("Error occurred while reading properties file: " + filepath, e);
        }
        return map;
    }
}
