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

import net.sourceforge.plantuml.core.DiagramDescription;

/**
 * Holds the result of rendering a PlantUML diagram.
 * 
 * @author Yorrick Josuttis
 */
public final class PlantUMLRenderResult {

    private final byte[] imageBytes;
    private final DiagramDescription description;

    /**
     * Constructs the rendering result of a PlantUML diagram.
     * 
     * @param imageBytes the image bytes
     * @param description the diagram description
     */
    public  PlantUMLRenderResult(final byte[] imageBytes, final DiagramDescription description) {
        this.imageBytes = imageBytes;
        this.description = description;
    }

    public byte[] imageBytes() {
        return this.imageBytes;
    }

    public DiagramDescription description() {
        return this.description;
    }

}
