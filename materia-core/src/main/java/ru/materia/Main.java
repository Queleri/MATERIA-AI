package ru.materia;

import ru.materia.model.FurniturePart;
import ru.materia.model.design.DesignProject;
import ru.materia.model.design.PartDefinition;
import ru.materia.model.design.PartInstance;
import ru.materia.model.design.Transform3D;
import ru.materia.model.design.geometry.BoxGeometry;
import ru.materia.model.specification.ProductSpecification;
import ru.materia.service.DeskCalculator;
import ru.materia.service.WardrobeCalculator;
import ru.materia.service.ai.FallbackProductAnalyzer;
import ru.materia.service.ai.GeminiProductAnalyzer;
import ru.materia.service.ai.gemini.GeminiRequestBuilder;
import ru.materia.service.ai.groq.GroqProductAnalyzer;
import ru.materia.service.ai.groq.GroqRequestBuilder;
import ru.materia.service.ai.http.AiHttpClient;
import ru.materia.service.json.ProductJsonConverter;

import java.io.IOException;
import java.util.List;


public class Main {

    public static void main(String[] args) throws Exception {

        String geminiKey = System.getenv("GEMINI_API_KEY");
        String groqKey = System.getenv("GROQ_API_KEY");

        if (geminiKey == null || geminiKey.isBlank())
            throw new IllegalStateException("API-ключ Gemini не найден");

        if (groqKey == null || groqKey.isBlank())
            throw new IllegalStateException("API-ключ Groq не найден");

        ProductJsonConverter converter = new ProductJsonConverter();
        AiHttpClient httpClient = new AiHttpClient();

        GeminiProductAnalyzer geminiAnalyzer = new GeminiProductAnalyzer(
                httpClient, converter, geminiKey, new GeminiRequestBuilder()
        );

        GroqProductAnalyzer groqAnalyzer = new GroqProductAnalyzer(
                httpClient, converter, groqKey, new GroqRequestBuilder()
        );

        FallbackProductAnalyzer analyzer = new FallbackProductAnalyzer(
                geminiAnalyzer, groqAnalyzer
        );

        String description = """
        Создай спецификацию деревянного шкафа.
        Ширина 1200 мм, высота 2000 мм, глубина 600 мм.
        Две распашные двери и три внутренние полки.
        """;

        ProductSpecification specification = analyzer.analyze(description);

        System.out.println("=== Спецификация изделия ===");
        System.out.println(converter.toJson(specification));

        WardrobeCalculator calculator = new WardrobeCalculator();
        List<FurniturePart> parts = calculator.calculate(specification);

        System.out.println("\n=== Конструктивные детали шкафа ===");

        for (FurniturePart part : parts)
            System.out.println(part);

        BoxGeometry geometry = new BoxGeometry(1200, 25, 600);

        PartDefinition tabletop = new PartDefinition(
                "top-1", "Столешница", geometry, null
        );

        PartInstance tabletopInstance = new PartInstance(
                "instance-1", "top-1",
                new Transform3D(0, 737.5, 0, 0, 0, 0)
        );

        DesignProject project = new DesignProject(
                "project-1",
                "Письменный стол",
                List.of(tabletop),
                List.of(tabletopInstance)
        );

        System.out.println("Проект: " + project.getName());
        System.out.println("Типов деталей: " + project.getDefinitions().size());
        System.out.println("Экземпляров: " + project.getInstances().size());
        System.out.println("Объём столешницы: " + geometry.volumeMm3() + " мм³");

    }
}