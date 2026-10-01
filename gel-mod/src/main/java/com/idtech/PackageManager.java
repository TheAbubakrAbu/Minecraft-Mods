/*
 * Decompiled with CFR 0.152; Minecraft names restored with MCP mappings.
 */
package com.idtech;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystemNotFoundException;
import java.nio.file.FileSystems;
import java.nio.file.FileVisitOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.stream.Stream;

public class PackageManager {
    public static Set<Class> loadClassesInPackage(String packageName) {
        HashSet<Class> classes = new HashSet<Class>();
        String packageNameSlashed = packageName.replace('.', '/');
        System.out.println("Loading Classes in Package: " + packageName);
        URL directoryURL = Thread.currentThread().getContextClassLoader().getResource(packageNameSlashed);
        if (directoryURL == null) {
            System.out.println("Could not retrieve URL resource: " + packageNameSlashed);
            return classes;
        }
        String directoryString = directoryURL.getFile();
        System.out.println("Directory String: " + directoryString);
        if (directoryString == null) {
            System.out.println("Could not find directory for URL resource: " + packageNameSlashed);
            return classes;
        }
        try {
            Path directoryPath;
            HashMap<String, String> env = new HashMap<String, String>();
            env.put("create", "true");
            try {
                directoryPath = Paths.get(directoryURL.toURI());
            }
            catch (FileSystemNotFoundException e) {
                FileSystem fs = FileSystems.newFileSystem(directoryURL.toURI(), env);
                directoryPath = Paths.get(directoryURL.toURI());
                System.out.println("Opened Jar File Filesystem");
            }
            Stream<Path> directoryWalker = Files.walk(directoryPath, new FileVisitOption[0]);
            Iterator it = directoryWalker.iterator();
            while (it.hasNext()) {
                String fileName = ((Path)it.next()).getFileName().toString();
                System.out.println("File Name: " + fileName);
                if (!fileName.endsWith(".class")) continue;
                fileName = fileName.substring(0, fileName.length() - 6);
                try {
                    classes.add(Class.forName(packageName + "." + fileName));
                }
                catch (ClassNotFoundException e) {
                    System.out.println(packageName + "." + fileName + " does not appear to be a valid class.");
                }
            }
            directoryWalker.close();
        }
        catch (URISyntaxException e) {
            System.out.println("Could not convert " + directoryURL + " to a file.");
        }
        catch (IOException e1) {
            e1.printStackTrace();
        }
        return classes;
    }

    void walkJar(String path, URI uri) {
    }
}

