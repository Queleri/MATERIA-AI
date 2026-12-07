
package ru.materia.model.design;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class DesignProject {

    private final String id;
    private final String name;
    private final List<PartDefinition> definitions;
    private final List<PartInstance> instances;

    public DesignProject(String id, String name,
                         List<PartDefinition> definitions,
                         List<PartInstance> instances) {

        if (id == null || id.isBlank())
            throw new IllegalArgumentException("ID проекта не может быть пустым");

        if (name == null || name.isBlank())
            throw new IllegalArgumentException("Название проекта не может быть пустым");

        if (definitions == null || instances == null)
            throw new IllegalArgumentException("Списки деталей не могут быть null");

        this.id = id;
        this.name = name;
        this.definitions = List.copyOf(definitions);
        this.instances = List.copyOf(instances);

        validate();
    }

    private void validate() {
        Set<String> definitionIds = new HashSet<>();
        Set<String> instanceIds = new HashSet<>();

        for (PartDefinition definition : definitions) {
            if (!definitionIds.add(definition.getId()))
                throw new IllegalArgumentException("Повторяется ID детали: " + definition.getId());
        }

        for (PartInstance instance : instances) {
            if (!instanceIds.add(instance.getId()))
                throw new IllegalArgumentException("Повторяется ID экземпляра: " + instance.getId());

            if (!definitionIds.contains(instance.getDefinitionId()))
                throw new IllegalArgumentException("Не найдена деталь: " + instance.getDefinitionId());
        }
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<PartDefinition> getDefinitions() { return definitions; }
    public List<PartInstance> getInstances() { return instances; }
}
