/***************************************************************************
 * Copyright 2026 Kieker Project (http://kieker-monitoring.net)
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 ***************************************************************************/
package kieker.visualization.trace.plantuml;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.util.List;

import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TemporaryFolder;
import org.junit.runner.RunWith;

import kieker.tools.common.TraceAnalysisParameters;
import kieker.tools.trace.analysis.TraceAnalysisToolMain;

import junitparams.JUnitParamsRunner;
import junitparams.Parameters;
import net.sourceforge.plantuml.FileFormat;

/**
 * Class to test the behavior of {@link PlantUMLFileGenerator}.
 * 
 * @author Yorrick Josuttis
 */
@RunWith(JUnitParamsRunner.class)
public class TestPlantUMLFileGenerator {

    private static final String ASSEMBLY_SEQUENCE_DIAGRAM_FN = "assemblySequenceDiagram-1.puml";
    private static final String DEPLOYMENT_SEQUENCE_DIAGRAM_FN = "deploymentSequenceDiagram-1.puml";
    private static final String ASSEMBLY_COMPONENT_DEPENDENCY_GRAPH_FN = "assemblyComponentDependencyGraph.puml";
    private static final String ASSEMBLY_OPERATION_DEPENDENCY_GRAPH_FN = "assemblyOperationDependencyGraph.puml";
    private static final String CONTAINER_DEPENDENCY_GRAPH_FN = "containerDependencyGraph.puml";
    private static final String DEPLOYMENT_COMPONENT_DEPENDENCY_GRAPH_FN = "deploymentComponentDependencyGraph.puml";
    private static final String DEPLOYMENT_OPERATION_DEPENDENCY_GRAPH_FN = "deploymentOperationDependencyGraph.puml";
    private static final String AGGREGATED_ASSEMBLY_CALL_TREE_FN = "aggregatedAssemblyCallTree.puml";
    private static final String AGGREGATED_DEPLOYMENT_CALL_TREE_FN = "aggregatedDeploymentCallTree.puml";
    private static final String CALL_TREE_FN = "callTree-1.puml";

    private static final String EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION = "(2 participants)";
    private static final String EXPECTED_DOT_GRAPH_DESCRIPTION = "(Dot)";
    private static final String EXPECTED_ERROR_DESCRIPTION = "(Error)";

    @Rule
    public final TemporaryFolder temporaryFolder = new TemporaryFolder();

    private TraceAnalysisParameters parameters;
    private PlantUMLFileGenerator generator;

    @Before
    public void initialize() {
        this.parameters = new TraceAnalysisParameters();
        this.generator = new PlantUMLFileGenerator(parameters);
    }

    private static Object[] testDataSequenceDiagrams() {
        return new Object[] {
                new Object[] { ASSEMBLY_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
                new Object[] { ASSEMBLY_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
                new Object[] { ASSEMBLY_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
                new Object[] { DEPLOYMENT_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
                new Object[] { DEPLOYMENT_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
                new Object[] { DEPLOYMENT_SEQUENCE_DIAGRAM_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_SEQUENCE_DIAGRAM_DESCRIPTION },
        };
    }

    private static Object[] testDataDependencyGraphs() {
        return new Object[] {
                new Object[] { ASSEMBLY_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { ASSEMBLY_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { ASSEMBLY_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { ASSEMBLY_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { ASSEMBLY_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { ASSEMBLY_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CONTAINER_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CONTAINER_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CONTAINER_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_COMPONENT_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { DEPLOYMENT_OPERATION_DEPENDENCY_GRAPH_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
        };
    }

    private static Object[] testDataCallTrees() {
        return new Object[] {
                new Object[] { AGGREGATED_ASSEMBLY_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { AGGREGATED_ASSEMBLY_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { AGGREGATED_ASSEMBLY_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { AGGREGATED_DEPLOYMENT_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PNG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { AGGREGATED_DEPLOYMENT_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.SVG,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { AGGREGATED_DEPLOYMENT_CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PDF,
                        EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PNG, EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.SVG, EXPECTED_DOT_GRAPH_DESCRIPTION },
                new Object[] { CALL_TREE_FN, net.sourceforge.plantuml.FileFormat.PDF, EXPECTED_DOT_GRAPH_DESCRIPTION },
        };
    }

    private String readFile(final String path) throws IOException {
        final InputStream inputStream = getClass().getResourceAsStream(path);
        final byte[] encoded = inputStream.readAllBytes();
        return new String(encoded);
    }

    @Test
    @Parameters(method = "testDataSequenceDiagrams, testDataDependencyGraphs, testDataCallTrees")
    public void testGenerateImage(final String pumlFileName, final FileFormat format, final String expectedDescription)
            throws Exception {
        final String pumlSource = readFile(pumlFileName);
        final PlantUMLRenderResult result = generator.generateImage(pumlSource, format);

        org.junit.Assert.assertEquals(expectedDescription, result.description().getDescription());
    }

    @Test
    public void testGenerateImageWithErrorMessage() throws Exception {
        final String pumlSource = "@startuml\n" + //
                "digraph G {\n" + //
                "}\n" + //
                "@enduml";
        final FileFormat format = net.sourceforge.plantuml.FileFormat.PNG;
        final PlantUMLRenderResult result = generator.generateImage(pumlSource, format);

        org.junit.Assert.assertEquals(EXPECTED_ERROR_DESCRIPTION, result.description().getDescription());
    }

    @Test
    public void testGenerateImageWithoutWrapper() throws Exception {
        /* Test case without wrapper, i.e., without @start.../@end... syntax */
        final String pumlSource = "qwertyuiop";
        final FileFormat format = net.sourceforge.plantuml.FileFormat.PNG;
        final PlantUMLRenderResult result = generator.generateImage(pumlSource, format);

        org.junit.Assert.assertNull(result.description());
    }

    @Test
    public void testGenerateImageWithEmptyString() throws Exception {
        final String pumlSource = "";
        final FileFormat format = net.sourceforge.plantuml.FileFormat.PNG;
        final PlantUMLRenderResult result = generator.generateImage(pumlSource, format);

        org.junit.Assert.assertNull(result.description());
    }

    @Test
    public void testPipeline() throws Exception {

        final String inputDir = getClass().getResource("kieker-logs/kieker-20250426-154511-7665070184524-UTC--KIEKER").getPath();
        final String outputDir = temporaryFolder.getRoot().getAbsolutePath();
        final String[] args = new String[] { "--inputdirs", inputDir,
                "--outputdir", outputDir,
                "--plot-Aggregated-Assembly-Call-Tree",
                "--graphics-engine", "PLANTUML",
                "--png", "--svg", "--pdf" };

        final TraceAnalysisToolMain tool = new TraceAnalysisToolMain();
        final TraceAnalysisParameters pipelineParameters = new TraceAnalysisParameters();

        final int result = tool.run("Trace Analysis Tool", "trace-analysis", args, pipelineParameters);
        org.junit.Assert.assertEquals(0, result);

        final File generatedFile = new File(outputDir, "aggregatedAssemblyCallTree.puml");
        org.junit.Assert.assertTrue(generatedFile.exists());

        final File generatedPng = new File(outputDir, "aggregatedAssemblyCallTree.png");
        final File generatedSvg = new File(outputDir, "aggregatedAssemblyCallTree.svg");
        final File generatedPdf = new File(outputDir, "aggregatedAssemblyCallTree.pdf");
        org.junit.Assert.assertTrue(generatedPng.exists());
        org.junit.Assert.assertTrue(generatedSvg.exists());
        org.junit.Assert.assertTrue(generatedPdf.exists());
        
        final File expectedFile = new File(getClass().getResource("aggregatedAssemblyCallTree.puml").getPath());

        if (!expectedFile.exists()) {
                throw new IOException("Could not find the file " + expectedFile.toString());
        }

        // compare generated file with expected file
        final List<String> generatedLines = Files.readAllLines(generatedFile.toPath());
        final List<String> expectedLines = Files.readAllLines(expectedFile.toPath());
        org.junit.Assert.assertEquals(generatedLines.size(), expectedLines.size());
        for (int i = 0; i < generatedLines.size(); i++) {
            org.junit.Assert.assertEquals(expectedLines.get(i), generatedLines.get(i));
        }

    }

}