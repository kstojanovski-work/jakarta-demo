package com.example.jakartademo.architecture;

import static com.tngtech.archunit.library.Architectures.layeredArchitecture;

import com.tngtech.archunit.core.importer.ImportOption;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;
import static com.tngtech.archunit.library.dependencies.SlicesRuleDefinition.slices;

@AnalyzeClasses(packages = "com.example.jakartademo", importOptions = ImportOption.DoNotIncludeTests.class)
class OnionArchitectureTest {

    @ArchTest
    static final ArchRule onion_layers_are_respected = layeredArchitecture()
            .consideringOnlyDependenciesInLayers()
            .layer("Domain").definedBy("com.example.jakartademo..domain..")
            .layer("Application").definedBy("com.example.jakartademo..application..")
            .layer("Infrastructure").definedBy("com.example.jakartademo..infrastructure..")
            .whereLayer("Domain").mayOnlyBeAccessedByLayers("Application", "Infrastructure")
            .whereLayer("Application").mayOnlyBeAccessedByLayers("Infrastructure")
            .whereLayer("Infrastructure").mayNotBeAccessedByAnyLayer();

    @ArchTest
    static final ArchRule top_level_modules_are_cycle_free = slices()
            .matching("com.example.jakartademo.(*)..")
            .should()
            .beFreeOfCycles();

    @ArchTest
    static final ArchRule application_layer_does_not_depend_on_jax_rs = noClasses()
            .that()
            .resideInAPackage("com.example.jakartademo..application..")
            .should()
            .dependOnClassesThat()
            .resideInAnyPackage("jakarta.ws.rs..");

    @ArchTest
    static final ArchRule domain_and_application_are_framework_free = noClasses()
            .that()
            .resideInAnyPackage("com.example.jakartademo..domain..", "com.example.jakartademo..application..")
            .should()
            .dependOnClassesThat()
            .resideInAnyPackage(
                    "jakarta.enterprise..",
                    "jakarta.inject..",
                    "jakarta.transaction..",
                    "jakarta.persistence..",
                    "jakarta.validation..");
}
