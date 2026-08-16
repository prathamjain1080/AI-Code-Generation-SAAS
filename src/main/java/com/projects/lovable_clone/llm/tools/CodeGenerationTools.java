package com.projects.lovable_clone.llm.tools;

import com.projects.lovable_clone.service.ProjectFileService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Slf4j
public class CodeGenerationTools {

    private final ProjectFileService projectFileService;
    private final Long projectId;

    @Tool(
            name = "read_files",
            description = """
        Read the complete contents of existing project files.

        Only request files that exist in the FILE_TREE.

        This tool MUST be used before modifying an existing file
        when its contents are not already known.
        """
    )
    public List<String> readFiles(
            @ToolParam(description = "List of relative paths (e.g., ['src/App.tsx'])")
            List<String> paths
    ) {
        long start = System.currentTimeMillis();

        log.info("========== TOOL CALL: read_files ==========");
        log.info("Project ID: {}", projectId);
        log.info("Requested files: {}", paths);
        log.info("Number of files: {}", paths.size());

        List<String> result = new ArrayList<>();

        for (String path : paths) {

            long fileStart = System.currentTimeMillis();

            String cleanPath = path.startsWith("/")
                    ? path.substring(1)
                    : path;

            log.info("Reading file: {}", cleanPath);

            String content = projectFileService
                    .getFileContent(projectId, cleanPath)
                    .content();

            log.info(
                    "Read {} | chars={} | time={}ms",
                    cleanPath,
                    content.length(),
                    System.currentTimeMillis() - fileStart
            );

            result.add(String.format(
                    "--- START OF FILE: %s ---\n%s\n--- END OF FILE ---",
                    cleanPath,
                    content
            ));
        }

        log.info(
                "========== TOOL COMPLETE | files={} | totalTime={}ms ==========",
                paths.size(),
                System.currentTimeMillis() - start
        );

        return result;
    }
}
