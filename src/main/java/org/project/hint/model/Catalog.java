package org.project.hint.model;

import lombok.Data;

import java.util.List;

// Справочники сервера игры, загружаемые через CatalogClient и кэшируемые в памяти (§14.6).
// Нужны ActionScorer для оценки вложений (курс → грейд → зарплата) и SituationAnalyzer для тегов.
// Если каталог не загрузился, сервис отвечает без оценки вложений — не падает (§14.6).
// Правка каталога через админку этого сервиса невозможна: каталог принадлежит серверу (§2).
@Data
public class Catalog {

    private String version;
    private List<BuildingType> buildingTypes;
    private List<JobGrade> jobGrades;
    private List<EducationProgram> educationPrograms;
    private List<Action> actions;
    private List<TypeEvent> typeEvents;

    @Data
    public static class BuildingType {
        private Long id;
        private String title; // используется как locationId
    }

    // Грейды карьеры: 8 веток, 30 грейдов (§1). Нужны для оценки карьерного роста.
    @Data
    public static class JobGrade {
        private Long id;
        private String title;
        private Integer level;
        private Integer salary;
        private Integer minEducation;
        private Integer minJobExperience;
    }

    // Курсы учебного центра Неофлекс (§1). Нужны для оценки вложений в обучение.
    @Data
    public static class EducationProgram {
        private Long id;
        private String title;
        private Integer cost;
        private Integer lessonCount;
        private Integer educationDelta;
        private Integer happinessDelta;
        private Long jobGradesId; // открываемый грейд [TBD: связь со знаком вопроса в схеме]
    }

    @Data
    public static class Action {
        private Long id;
        private String title;
        private Long buildingTypeId; // null если нет здания
        private Integer deltaMoney;
        private Integer deltaEducation;
        private Integer deltaHappiness;
        private String deltaTime; // INTERVAL → ISO-8601
        private Long typeEventsId;
    }

    @Data
    public static class TypeEvent {
        private Long id;
        private String title;
    }
}