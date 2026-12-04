package br.com.pantryfit.architecture;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.Architectures.layeredArchitecture;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;

@AnalyzeClasses(
        packages = "br.com.pantryfit",
        importOptions = ImportOption.DoNotIncludeTests.class)
class LayerArchitectureTest {

    @ArchTest
    static final ArchRule LAYERED_ARCHITECTURE_IS_RESPECTED = layeredArchitecture()
            .consideringOnlyDependenciesInLayers()
            .layer("Application").definedBy("br.com.pantryfit")
            .layer("Config").definedBy("..config..")
            .layer("Controller").definedBy("..controller..")
            .layer("Security").definedBy("..security..")
            .layer("Service").definedBy("..service..")
            .layer("Repository").definedBy("..repository..")
            .layer("Entity").definedBy("..entity..")
            .layer("DTO").definedBy("..dto..")
            .layer("Exception").definedBy("..exception..")
            .optionalLayer("Domain").definedBy("..domain..")
            .whereLayer("Application").mayNotBeAccessedByAnyLayer()
            .whereLayer("Config").mayOnlyBeAccessedByLayers("Application")
            .whereLayer("Controller").mayNotBeAccessedByAnyLayer()
            .whereLayer("Security").mayNotBeAccessedByAnyLayer()
            .whereLayer("Service").mayOnlyBeAccessedByLayers("Controller", "Security")
            .whereLayer("Repository").mayOnlyBeAccessedByLayers("Service")
            .whereLayer("Entity").mayOnlyBeAccessedByLayers("Service", "Repository", "Security")
            .whereLayer("DTO").mayOnlyBeAccessedByLayers("Controller", "Service", "Config")
            .whereLayer("Exception").mayOnlyBeAccessedByLayers("Controller", "Service", "Security")
            .whereLayer("Domain").mayOnlyBeAccessedByLayers("Entity", "DTO", "Service");

    @ArchTest
    static final ArchRule CONTROLLERS_DO_NOT_ACCESS_PERSISTENCE = noClasses()
            .that().resideInAPackage("..controller..")
            .should().dependOnClassesThat().resideInAnyPackage("..repository..", "..entity..");

    @ArchTest
    static final ArchRule DTOS_DO_NOT_DEPEND_ON_ENTITIES = noClasses()
            .that().resideInAPackage("..dto..")
            .should().dependOnClassesThat().resideInAPackage("..entity..");

    @ArchTest
    static final ArchRule EXCEPTIONS_DO_NOT_DEPEND_ON_DTO_OR_WEB = noClasses()
            .that().resideInAPackage("..exception..")
            .should().dependOnClassesThat().resideInAnyPackage(
                    "..dto..",
                    "..controller..",
                    "jakarta.servlet..",
                    "org.springframework.web..");

    @ArchTest
    static final ArchRule SECURITY_DOES_NOT_ACCESS_REPOSITORIES = noClasses()
            .that().resideInAPackage("..security..")
            .should().dependOnClassesThat().resideInAPackage("..repository..");

    @ArchTest
    static final ArchRule PACKAGES_ARE_FREE_OF_CYCLES = slices()
            .matching("br.com.pantryfit.(*)..")
            .should().beFreeOfCycles();
}
