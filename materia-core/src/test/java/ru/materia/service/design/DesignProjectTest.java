
package ru.materia.service.design;

import org.junit.jupiter.api.Test;
import ru.materia.model.design.DesignProject;
import ru.materia.model.design.PartDefinition;
import ru.materia.model.design.PartInstance;
import ru.materia.model.design.Transform3D;
import ru.materia.model.design.geometry.BoxGeometry;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DesignProjectTest {

    private PartDefinition definition(String id) {
        return new PartDefinition(id, "Ножка",
                new BoxGeometry(50, 725, 50), null);
    }

    private PartInstance instance(String id, String definitionId) {
        return new PartInstance(id, definitionId,
                new Transform3D(0, 0, 0, 0, 0, 0));
    }

    @Test
    void shouldCreateProject() {
        PartDefinition part = definition("leg-1");
        PartInstance leg = instance("instance-1", "leg-1");

        DesignProject project = new DesignProject(
                "project-1", "Стол",
                List.of(part), List.of(leg)
        );

        assertAll(
                () -> assertEquals("project-1", project.getId()),
                () -> assertEquals("Стол", project.getName()),
                () -> assertEquals(1, project.getDefinitions().size()),
                () -> assertEquals(1, project.getInstances().size())
        );
    }

    @Test
    void shouldAllowMultipleInstancesOfOneDefinition() {
        PartDefinition part = definition("leg-1");

        DesignProject project = new DesignProject(
                "project-1", "Стол",
                List.of(part),
                List.of(
                        instance("leg-a", "leg-1"),
                        instance("leg-b", "leg-1"),
                        instance("leg-c", "leg-1"),
                        instance("leg-d", "leg-1")
                )
        );

        assertEquals(1, project.getDefinitions().size());
        assertEquals(4, project.getInstances().size());
    }

    @Test
    void shouldRejectDuplicateDefinitionIds() {
        assertThrows(IllegalArgumentException.class,
                () -> new DesignProject(
                        "project-1", "Стол",
                        List.of(definition("part-1"), definition("part-1")),
                        List.of()
                ));
    }

    @Test
    void shouldRejectDuplicateInstanceIds() {
        assertThrows(IllegalArgumentException.class,
                () -> new DesignProject(
                        "project-1", "Стол",
                        List.of(definition("part-1")),
                        List.of(
                                instance("instance-1", "part-1"),
                                instance("instance-1", "part-1")
                        )
                ));
    }

    @Test
    void shouldRejectUnknownDefinition() {
        assertThrows(IllegalArgumentException.class,
                () -> new DesignProject(
                        "project-1", "Стол",
                        List.of(definition("part-1")),
                        List.of(instance("instance-1", "unknown-part"))
                ));
    }

    @Test
    void shouldRejectInvalidProjectData() {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new DesignProject(null, "Стол", List.of(), List.of())),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new DesignProject("project-1", " ", List.of(), List.of())),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new DesignProject("project-1", "Стол", null, List.of())),
                () -> assertThrows(IllegalArgumentException.class,
                        () -> new DesignProject("project-1", "Стол", List.of(), null))
        );
    }

    @Test
    void shouldProtectListsFromModification() {
        List<PartDefinition> definitions = new ArrayList<>();
        definitions.add(definition("part-1"));

        List<PartInstance> instances = new ArrayList<>();
        instances.add(instance("instance-1", "part-1"));

        DesignProject project = new DesignProject(
                "project-1", "Стол", definitions, instances
        );

        definitions.clear();
        instances.clear();

        assertEquals(1, project.getDefinitions().size());
        assertEquals(1, project.getInstances().size());

        assertThrows(UnsupportedOperationException.class,
                () -> project.getDefinitions().clear());

        assertThrows(UnsupportedOperationException.class,
                () -> project.getInstances().clear());
    }

    @Test
    void shouldAllowEmptyProject() {
        DesignProject project = new DesignProject(
                "project-1", "Новый проект",
                List.of(), List.of()
        );

        assertTrue(project.getDefinitions().isEmpty());
        assertTrue(project.getInstances().isEmpty());
    }
}
