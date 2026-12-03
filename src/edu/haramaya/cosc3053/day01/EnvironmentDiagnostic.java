package edu.haramaya.cosc3053.day01;

public class EnvironmentDiagnostic {

    public static void main(String[] args) {

        System.out.println("=== HARAMAYA CS: DAY 01 ===");

        String javaVer = System.getProperty("java.version");
        System.out.println("Java Version : " + javaVer);

        String osName = System.getProperty("os.name");
        String osArch = System.getProperty("os.arch");

        System.out.println("OS Name      : " + osName);
        System.out.println("OS Arch      : " + osArch);

        String userName = System.getProperty("user.name");
        System.out.println("User Name    : " + userName);
    }
}