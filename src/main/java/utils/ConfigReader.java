package utils;
import java.io.*;import java.util.*;
public class ConfigReader{
static Properties prop;
public static Properties initProp(){
prop=new Properties();
try{prop.load(new FileInputStream("src/main/java/config/config.properties"));}catch(Exception e){}
return prop;}
}