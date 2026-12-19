import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.regex.Pattern;
import java.util.zip.*;
import javax.tools.ToolProvider;

/** Offline build for JDK 25. Only the project classes, resources, sources and license are packaged. */
public class Build {
    static void add(ZipOutputStream zip, String name, Path file) throws IOException {
        var entry = new ZipEntry(name.replace('\\', '/'));
        entry.setTimeLocal(LocalDateTime.of(2000, 1, 1, 0, 0));
        zip.putNextEntry(entry);
        Files.copy(file, zip);
        zip.closeEntry();
    }

    public static void main(String[] args) throws Exception {
        if (args.length != 1) throw new IllegalArgumentException("Usage: java Build.java <Fabric 26.3 server folder>");
        var server = Path.of(args[0]).toRealPath();
        var resources = Path.of("src/main/resources");
        var sources = Path.of("src/main/java");
        var metadata = resources.resolve("fabric.mod.json");
        var version = Pattern.compile("\"version\"\\s*:\\s*\"([0-9.]+)\"").matcher(Files.readString(metadata));
        if (!version.find()) throw new IOException("Missing mod version");
        var cp = new ArrayList<String>();
        for (String rel : List.of("versions/26.3/server-26.3.jar", "mods/SkinsRestorer-Mod-Fabric-15.12.6.jar")) {
            cp.add(server.resolve(rel).toRealPath().toString());
        }
        try (var libs = Files.walk(server.resolve("libraries"))) {
            libs.filter(p -> p.toString().endsWith(".jar")).map(Path::toString).sorted().forEach(cp::add);
        }
        var output = Files.createDirectories(Path.of("build/libs"));
        var classes = Files.createTempDirectory(output.getParent(), "classes-");
        var options = new ArrayList<>(List.of("--release", "25", "-encoding", "UTF-8", "-proc:none",
                "-cp", String.join(File.pathSeparator, cp), "-d", classes.toString()));
        List<Path> files;
        try (var tree = Files.walk(sources)) {
            files = tree.filter(p -> p.toString().endsWith(".java")).sorted().toList();
        }
        files.forEach(file -> options.add(file.toString()));
        if (ToolProvider.getSystemJavaCompiler().run(null, null, null, options.toArray(String[]::new)) != 0)
            throw new IOException("Compilation failed. Check the local server libraries and JDK.");
        var jar = output.resolve("SkinJoinFix-" + version.group(1) + "-26.3-SR15.12.6.jar");
        try (var out = new ZipOutputStream(Files.newOutputStream(jar)); var tree = Files.walk(classes)) {
            add(out, "fabric.mod.json", metadata);
            add(out, "skinjoinfix.mixins.json", resources.resolve("skinjoinfix.mixins.json"));
            add(out, "LICENSE", Path.of("LICENSE"));
            for (var file : files) add(out, sources.relativize(file).toString(), file);
            for (var file : tree.filter(p -> p.toString().endsWith(".class")).sorted().toList())
                add(out, classes.relativize(file).toString(), file);
        }
        System.out.println(jar);
    }
}
